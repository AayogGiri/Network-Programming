import java.net.*;

public class UDPSocketOptionsExample {

    public static void main(String[] args) {
        DatagramSocket socket = null;
        MulticastSocket multicastSocket = null;

        try {
            // Create a regular UDP socket for unicast communication
            socket = new DatagramSocket();  // No need to bind here, as this can be done when sending/receiving

            // Set socket options for a regular UDP socket

            // 1. SO_REUSEADDR - Allows the reuse of local addresses
            socket.setReuseAddress(true);
            System.out.println("SO_READDRESS set: true");

            // 2. SO_RCVBUF - Set the receive buffer size
            socket.setReceiveBufferSize(4096);
            System.out.println("SO_RCVBUF set to: " + socket.getReceiveBufferSize());

            // 3. SO_SNDBUF - Set the send buffer size
            socket.setSendBufferSize(4096);
            System.out.println("SO_FINDBUGS set to: " + socket.getSendBufferSize());

            // 4. SO_BROADCAST - Allow broadcasting
            socket.setBroadcast(true);
            System.out.println("SO_BROADCAST set: true");

            // 5. SO_TIMEOUT - Set a timeout (in milliseconds) for socket operations
            socket.setSoTimeout(10000); // 10 seconds
            System.out.println("SO_TIMEOUT set to: 10000ms");

            // 6. Sending a Datagram Packet (without binding the socket explicitly)
            String message = "Hello, World!";
            byte[] sendData = message.getBytes();
            DatagramPacket sendPacket = new DatagramPacket(sendData, sendData.length, InetAddress.getByName("localhost"), 12345);
            socket.send(sendPacket);
            System.out.println("Message sent: " + message);

            // Receiving a Datagram Packet
            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);
            String receivedMessage = new String(receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println("Message received: " + receivedMessage);

            // Now working with multicast - MulticastSocket
            // 7. IP_TTL - Set the Time to Live (TTL) for packets
            multicastSocket = new MulticastSocket();  // Automatically binds to a port when sending/receiving
            multicastSocket.setTimeToLive(64);  // Set TTL to 64 for multicast packets
            System.out.println("IP_TTL set to: 64");

            // 8. IP_MULTICAST_TTL - Set the TTL for multicast packets (same method in MulticastSocket)
            multicastSocket.setTimeToLive(255);  // Set TTL to 255 for multicast packets
            System.out.println("IP_MULTICAST_TTL set to: 255");

            // 9. IP_MULTICAST_LOOP - Disable receiving own multicast packets
            multicastSocket.setLoopbackMode(false);  // Disable receiving own multicast packets
            System.out.println("IP_MULTICAST_LOOP set: false");

            // Sending a multicast packet
            String multicastMessage = "Hello Multicast!";
            byte[] multicastData = multicastMessage.getBytes();
            InetAddress multicastGroup = InetAddress.getByName("230.0.0.1");  // A sample multicast address
            DatagramPacket multicastPacket = new DatagramPacket(multicastData, multicastData.length, multicastGroup, 12345);
            multicastSocket.send(multicastPacket);
            System.out.println("Multicast message sent: " + multicastMessage);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the sockets
            if (socket != null && !socket.isClosed()) {
                socket.close();
                System.out.println("Socket closed.");
            }
            if (multicastSocket != null && !multicastSocket.isClosed()) {
                multicastSocket.close();
                System.out.println("Multicast socket closed.");
            }
        }
    }
}