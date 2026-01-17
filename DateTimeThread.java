import java.net.Socket;
import java.io.PrintWriter;
import java.util.Date;

public class DateTimeThread extends Thread {

    private Socket socket;

    public DateTimeThread(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            PrintWriter out =
                    new PrintWriter(socket.getOutputStream(), true);

            out.println(new Date().toString());
            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
