import java.rmi.*;

public interface Rem extends Remote {
    int addNum(int a, int b) throws RemoteException;
    int subNum(int a, int b) throws RemoteException;
}
