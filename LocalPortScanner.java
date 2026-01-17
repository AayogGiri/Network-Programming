import java.net.ServerSocket;

public class LocalPortScanner {
    public static void main(String[] args) {
        for(int port=1; port<=6335;port++)
        try{
            ServerSocket ss=new ServerSocket(port);



        } catch (Exception e) {
//            e.printStackTrace();
            System.out.println(e.getMessage());
            System.out.println(port);

        }
    }
}
