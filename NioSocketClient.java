import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;

public class NioSocketClient {

    public static void main(String[] args) throws IOException {

        SocketChannel socketChannel = SocketChannel.open();

        socketChannel.configureBlocking(false);

        socketChannel.connect(new InetSocketAddress("localhost", 6000));

        while (!socketChannel.finishConnect()) {
            System.out.println("Connecting...");
        }
        System.out.println("Connected to server");
        ByteBuffer buffer = ByteBuffer.allocate(1024);
        buffer.put("Hello Server".getBytes());
        buffer.clear();
        socketChannel.read(buffer);
        buffer.flip();
        System.out.println("Server says:" + new String(buffer.array(), 0, buffer.limit()));
        socketChannel.close();
    }
    }
