import java.net.Socket;
import java.net.InetAddress;

public class SocketInfo {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 1078);
            InetAddress inet = socket.getInetAddress();

            System.out.println("Host Address: " + inet.getHostAddress());
            System.out.println("Host Name: " + inet.getHostName());
            System.out.println("Port: " + socket.getPort());
            System.out.println("Local Port: " + socket.getLocalPort());

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
