import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class ServeurChatImpl extends UnicastRemoteObject implements ServeurChat {
    private Map<String, ClientChat> clientsConnectes;
    protected ServeurChatImpl() throws RemoteException {
        super();
        this.clientsConnectes = new HashMap<String, ClientChat>();
    }

    @Override
    public synchronized boolean seConnecter(String pseudo, ClientChat cc) throws RemoteException {
        if(clientsConnectes.containsKey(pseudo)){
            System.out.println("Refus de connexion : Le pseudo '" + pseudo + "' est déjà pris.");
            return false;
        }
        clientsConnectes.put(pseudo, cc);
        System.out.println(pseudo + " vient de rejoindre le tchat.");
        diffuserMessage("SERVEUR", ">>> " + pseudo + " a rejoint la conversation !");
        return true;

    }

    private void diffuserMessage(String emetteur, String msg) {
        for(String pseudo : clientsConnectes.keySet()){
            try{
                ClientChat cc = clientsConnectes.get(pseudo);
                if(!pseudo.equals(emetteur)){
                    cc.afficherMessage(msg);
                }
            } catch (RemoteException e) {
            }
        }
    }

    @Override
    public void envoyerMessage(String pseudo, String message) throws RemoteException {
        String messageFormat = pseudo + " > " + message;
        System.out.println(messageFormat);
        diffuserMessage(pseudo, messageFormat);
    }

    @Override
    public synchronized void seDeconnecter(String pseudo) throws RemoteException {
        if(clientsConnectes.containsKey(pseudo)){
            clientsConnectes.remove(pseudo);
            System.out.println(pseudo + " est parti.");
            diffuserMessage("SERVEUR", "<<< " + pseudo + " a quitté le tchat.");
        }
    }
    public static void main(String[] args) {
        try{
            LocateRegistry.createRegistry(1099);
            ServeurChatImpl serveur = new ServeurChatImpl();
            Naming.rebind("ChatService", serveur);
            System.out.println("Serveur de Tchat démarré !");
        } catch (RemoteException  | MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}
