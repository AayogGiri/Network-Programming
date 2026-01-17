import java.net.ServerSocket;

public class LowPortServer {

    public static void main(String[] args) {
        try {
            ServerSocket server = new ServerSocket(80); // low port
            System.out.println("Low Port Server running on port 80");

            while (true) {
                server.accept(); // waits for scanner/client
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
