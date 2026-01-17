import java.net.Socket;

public class LowPortScanner {

    public static void main(String[] args) {
        String host = "localhost";

        for (int port = 1; port <= 1024; port++) {
            try {
                Socket socket = new Socket(host, port);
                System.out.println("Port " + port + " is OPEN");
                socket.close();
            } catch (Exception e) {
                // Port is closed
            }
        }
    }
}
