import java.net.Socket;
import java.io.PrintWriter;
import java.util.Date;
import java.util.logging.Logger;

public class DateTimeThreadL extends Thread {

    private Socket socket;
    private static Logger log = Logger.getLogger("request");

    public DateTimeThreadL(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            PrintWriter out =
                    new PrintWriter(socket.getOutputStream(), true);

            out.println(new Date().toString());
            log.info("Date sent to client " + socket.getInetAddress());

            socket.close();
        } catch (Exception e) {
            log.warning("Thread error: " + e.getMessage());
        }
    }
}
