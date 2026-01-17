import javax.net.ssl.SSLServerSocketFactory;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerSocketEx {
    public static void main(String[] args) {
        try{
            SSLServerSocketFactory factory=(SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
            ServerSocket serverSocket=factory.createServerSocket();
            Socket s=serverSocket.accept();
            System.out.println(s+"Cient Accepted and Connected");
            s.close();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
