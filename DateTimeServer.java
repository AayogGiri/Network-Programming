import java.net.ServerSocket;
import java.net.Socket;

public class DateTimeServer {

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(1078);
            System.out.println("DateTime Server started");

            while (true) {
                Socket client = server.accept();
                new DateTimeThread(client).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
