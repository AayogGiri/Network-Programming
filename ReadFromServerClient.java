import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.logging.Logger;

public class ReadFromServerClient {

    private static Logger log = Logger.getLogger("request");

    public static void main(String[] args) {

        try {
            // Connect to server
            Socket socket = new Socket("localhost", 1078);
            log.info("Connected to server");

            // Read data from server
            BufferedReader in =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String serverMsg = in.readLine();
            log.info("Message from server: " + serverMsg);

            // Close connection
            socket.close();
            log.info("Connection closed");

        } catch (Exception e) {
            log.warning("Client error: " + e.getMessage());
        }
    }
}
