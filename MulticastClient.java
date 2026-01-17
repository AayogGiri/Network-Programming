import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.UnknownHostException;

public class MulticastClient {

    private static final String INET_ADDR = "224.0.0.3";
    private static final int PORT = 8888;

    public static void main(String[] args) throws UnknownHostException {

        InetAddress address = InetAddress.getByName(INET_ADDR);
        byte[] buffer = new byte[256];

        try (MulticastSocket socket = new MulticastSocket(PORT)) {

            // Join multicast group
            socket.joinGroup(address);

            System.out.println("Multicast Client started. Listening...");

            while (true) {
                DatagramPacket packet =
                        new DatagramPacket(buffer, buffer.length);

                socket.receive(packet);

                // Convert only received bytes to String
                String msg = new String(
                        packet.getData(),
                        0,
                        packet.getLength()
                );

                System.out.println("Socket 1 received msg: " + msg);
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}