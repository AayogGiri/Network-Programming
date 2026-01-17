import java.net.Socket;
import java.io.PrintWriter;

public class WriteToServer {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 1078);

            PrintWriter out =
                    new PrintWriter(socket.getOutputStream(), true);

            out.println("Hello Server");

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
