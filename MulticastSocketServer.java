import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;

public class MulticastSocketServer {

    private static final String INET_ADDR = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args)
            throws UnknownHostException, InterruptedException {

        InetAddress group = InetAddress.getByName(INET_ADDR);

        // Multicast socket used to send datagrams
        try (MulticastSocket socket = new MulticastSocket()) {

            for (int i = 0; i < 5; i++) {
                String msg = "Sent message no " + i;
                byte[] buffer = msg.getBytes(StandardCharsets.UTF_8);

                DatagramPacket packet =
                        new DatagramPacket(buffer, buffer.length, group, PORT);

                socket.send(packet);
                System.out.println("Server sent packet with msg: " + msg);

                Thread.sleep(500);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}