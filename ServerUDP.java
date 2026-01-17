import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class ServerUDP {

    public static void main(String[] args) throws IOException {

        // Create DatagramSocket at port 5555
        DatagramSocket ds = new DatagramSocket(5555);
        System.out.println("Server Started & Ready...");

        // Receive data
        byte[] buffer = new byte[1000];
        DatagramPacket dp = new DatagramPacket(buffer, buffer.length);
        ds.receive(dp);

        String receivedMsg = new String(dp.getData(), 0, dp.getLength());
        System.out.println("Client says: " + receivedMsg);

        // Send response to client
        String msg = "Hello, I'm Server...";
        byte[] data = msg.getBytes();

        InetAddress ia = dp.getAddress(); // client's address
        int port = dp.getPort();          // client's port

        DatagramPacket dp1 = new DatagramPacket(data, data.length, ia, port);
        ds.send(dp1);

        ds.close();
    }
}
