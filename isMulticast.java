import java.net.InetAddress;

public class isMulticast {
    public static void main(String[] args) {
        try{
            InetAddress add = InetAddress.getByName("all-systems.mcast.net");
            System.out.println("Name is" + add.getHostName());
            System.out.println("Address is" + add.getHostAddress());
            System.out.println(add.isAnyLocalAddress());
            System.out.println(add.isMulticastAddress());


        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e);


        }
    }
}
