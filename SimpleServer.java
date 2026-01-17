import java.net.ServerSocket;
import java.net.Socket;

public class SimpleServer {


    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(1078);
            System.out.println("Server started... Waiting for client");

            Socket client = server.accept();
            System.out.println("Client connected");

            client.close();
            server.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
