import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ReadFromServer {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 1078);

            BufferedReader in =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String msg = in.readLine();
            System.out.println("Server says: " + msg);

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

