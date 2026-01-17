import java.net.InetAddress;

public class isLinkLocal {
    public static void main(String[] args) {
        try{
            InetAddress add = InetAddress.getByName("www.facebook.com");
            System.out.println("Name is" + add.getHostName());
            System.out.println("Address is" + add.getHostAddress());
            System.out.println(add.isLinkLocalAddress());

        }
        catch(Exception e){
            e.printStackTrace();

            System.out.println(e);


        }
    }
}
