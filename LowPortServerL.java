import java.net.ServerSocket;
import java.util.logging.Logger;

public class LowPortServerL {

    private static Logger log = Logger.getLogger("request");

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(80); // low port
            log.info("Low Port Server running on port 80");

            while (true) {
                server.accept();
                log.info("Connection detected on port 80");
            }

        } catch (Exception e) {
            log.warning("Low port error: " + e.getMessage());
        }
    }
}
