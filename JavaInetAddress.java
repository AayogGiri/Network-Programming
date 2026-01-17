import java.net.InetAddress;
import java.net.UnknownHostException;

public class JavaInetAddress {
    public static void main(String[] args){
        try {
            InetAddress ip1 = InetAddress.getByName("www.asm.edu.np");
            System.out.println(ip1);
            System.out.println("IP address:" +ip1);

            InetAddress ip2 = InetAddress.getByName("www.google.com");
            System.out.println(ip2);
            System.out.println("IP address: " + ip2);

//                InetAddress ip3[] = InetAddress.getAllByName("www.google.com");
//                for (int i = 0; i < ip3.length; i++) {
//                    System.out.println("Google different ip:" + ip3[i]);
//                }
            if(ip1.equals(ip2)){
                System.out.println("Both are equal");
            }else{
                System.out.println("Both are unequal");
            }
        }catch (Exception e){
            e.printStackTrace();
            System.out.println(e);
        }
    }

}

