import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServeurChat extends Remote {
    boolean seConnecter(String pseudo, ClientChat cc) throws RemoteException;
    void envoyerMessage(String pseudo,String message) throws RemoteException;
    void seDeconnecter(String pseudo) throws RemoteException;
}
