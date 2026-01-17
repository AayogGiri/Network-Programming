import java.rmi.*;
import java.rmi.server.*;

public class Rem_impl extends UnicastRemoteObject implements Rem {

    Rem_impl() throws RemoteException {
        super();
    }

    public int addNum(int a, int b) {
        return a + b;
    }

    public int subNum(int a, int b) {
        return a - b;
    }
}
