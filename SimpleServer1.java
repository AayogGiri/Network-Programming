import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Logger;

public class SimpleServer1 {

    private static Logger log = Logger.getLogger("request");

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(1078);
            log.info("Server started... Waiting for client");

            Socket client = server.accept();
            log.info("Client connected from " + client.getInetAddress());

            client.close();
            server.close();

        } catch (Exception e) {
            log.warning("Error: " + e.getMessage());
        }
    }
}
