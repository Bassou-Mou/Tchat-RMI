import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class ClientChatImpl extends UnicastRemoteObject implements ClientChat {


    protected ClientChatImpl() throws RemoteException {
        super();
    }
    @Override
    public void afficherMessage(String message) throws RemoteException {
        System.out.println(message);
    }
    public static void main(String[] args)  {
        try{
            Scanner sc = new Scanner(System.in);
            ClientChatImpl me = new ClientChatImpl();
            ServeurChat serveur = (ServeurChat) Naming.lookup("ChatService");
            String pseudo = "";
            boolean connecte =false;
            System.out.println("--- BIENVENUE SUR LE TCHAT RMI ---");
            while(!connecte){
                System.out.print("Choisissez votre pseudo : ");
                pseudo = sc.nextLine();
                if(pseudo.isEmpty()) continue;
                connecte = serveur.seConnecter(pseudo,me);
                if (!connecte) {
                    System.out.println("Erreur : Ce pseudo est déjà pris ! Essayez-en un autre.");
                }
            }
            System.out.println("Connexion réussie ! Vous pouvez parler. Tapez 'exit' pour quitter.");
            System.out.println("----------------------------------------------------------------");
            while(true){
                    String msg = sc.nextLine();
                    if (msg.equalsIgnoreCase("exit")) {
                        serveur.seDeconnecter(pseudo);
                        System.out.println("Au revoir !");
                        System.exit(0);
                    }
                    serveur.envoyerMessage(pseudo,msg);
            }
        }catch(Exception e){
        }
    }
}
