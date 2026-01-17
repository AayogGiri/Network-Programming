import java.net.InetAddress;
import java.net.UnknownHostException;

public class factorymethodprogram{
    public static void main(String[] args) throws UnknownHostException {
        InetAddress ip1 = InetAddress.getLocalHost();
        System.out.println(ip1);

        InetAddress ip2 = InetAddress.getByName("www.youtube.com");
        System.out.println(ip2);
        System.out.println("IP address: " +ip2);

        InetAddress ip3[] = InetAddress.getAllByName("www.google.com");
        for(int i=0; i<ip3.length; i++){
            System.out.println("Google different ip:" +ip3[i]);
        }
    }
}