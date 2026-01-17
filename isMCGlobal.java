import java.net.InetAddress;

public class isMCGlobal {
    public static void main(String[] args) {
        try{
            InetAddress add = InetAddress.getByName("www.google.com");
            System.out.println("Name is" + add.getHostName());
            System.out.println("Address is" + add.getHostAddress());
            System.out.println(add.isAnyLocalAddress());
            System.out.println(add.isMCGlobal());
            System.out.println(add.isMCOrgLocal());
            System.out.println(add.toString());

        }
        catch(Exception e){
            e.printStackTrace();
            System.out.println(e);


        }
    }
}
