import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class MulticastServer {

    private static final String INET_ADDR = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args)
            throws UnknownHostException, InterruptedException {

        InetAddress address = InetAddress.getByName(INET_ADDR);

        try (DatagramSocket socket = new DatagramSocket()) {

            for (int i = 0; i < 5; i++) {

                String msg = "Sent message server no " + i;
                byte[] buffer = msg.getBytes();

                DatagramPacket packet = new DatagramPacket(
                        buffer,
                        buffer.length,
                        address,
                        PORT
                );

                socket.send(packet);

                System.out.println("Server sent msg: " + msg);

                Thread.sleep(500);
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}