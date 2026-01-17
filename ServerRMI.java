import java.rmi.registry.*;

public class ServerRMI {
    public static void main(String[] args) {
        try {
            Rem remObj = new Rem_impl();
            Registry registry = LocateRegistry.createRegistry(1888);
            registry.rebind("Rem", remObj);
            System.out.println("Server is running...");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
