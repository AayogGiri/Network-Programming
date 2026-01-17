import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class TimeClient {

    public static void main(String[] args) {
        try {
            Socket socket = new Socket("time.nist.gov", 13);

            BufferedReader in =
                    new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String time;
            while ((time = in.readLine()) != null) {
                System.out.println(time);
            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
