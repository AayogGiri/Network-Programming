import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Logger;

public class DateTimeServerL {

    private static Logger log = Logger.getLogger("request");

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(1078);
            log.info("DateTime Server started");

            while (true) {
                Socket client = server.accept();
                log.info("Client connected: " + client.getInetAddress());

                new DateTimeThread(client).start();
            }

        } catch (Exception e) {
            log.warning("Server error: " + e.getMessage());
        }
    }
}
