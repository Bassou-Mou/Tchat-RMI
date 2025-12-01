import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ClientChat extends Remote {
    void afficherMessage(String message) throws RemoteException;
}
