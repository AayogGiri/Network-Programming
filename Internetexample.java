import java.net.InetAddress;
import java.net.*;
import java.io.*;

public class Internetexample {
    public static void main(String[] args) {
        try{
            InetAddress ip = InetAddress.getByName("www.facebook.com");
            System.out.println("host name: " + ip.getHostName());
            System.out.println("IP Address: " + ip.getHostAddress());
        }catch (Exception e){
            e.printStackTrace();
            System.out.println(e);
        }
    }
}