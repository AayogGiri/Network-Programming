import java.net.InetAddress;

public class getLoopback {
    public static void main(String[] args) {
        try{
            InetAddress add = InetAddress.getByName("www.google.com");
            System.out.println("Name is" + add.getHostName());
            System.out.println("Address is" + add.getHostAddress());
            System.out.println(InetAddress.getLoopbackAddress());
            System.out.println(add.isLoopbackAddress());


        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e);


        }
    }
}

