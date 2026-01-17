import java.rmi.*;
import java.rmi.registry.*;
import java.util.*;

public class ClientRMI {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();
            System.out.print("Enter your name ");
            String name = sc.nextLine();

            Registry registry = LocateRegistry.getRegistry("192.168.1.105", 1888);
            Rem remObj = (Rem) registry.lookup("Rem");

            System.out.println("Sum = " + remObj.addNum(a, b));
            System.out.println("Difference = " + remObj.subNum(a, b));
            System.out.println("Difference = " + remObj.subNum(a, b));

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println(e);
        }
    }
}
