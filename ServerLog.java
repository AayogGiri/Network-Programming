import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerLog {
    public static void main(String[] args) {
        try{
            ServerSocket ss=new ServerSocket(4567);
//            Socket s=ss.accept();
//            BufferedReader in=new BufferedReader(InputStreamReader);




        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
