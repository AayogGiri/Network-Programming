import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;

public class NioSocketServer {
    public static void main(String[] args) throws IOException {

        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.configureBlocking(false);
        serverChannel.bind(new InetSocketAddress(400));

        System.out.println("NIO Server started on port 400");
        while (true) {
            SocketChannel clientChannel = serverChannel.accept();
             if(clientChannel!=null){
                 System.out.println("Client connected");
                 ByteBuffer buffer=ByteBuffer.allocate(1024);
                 int bytesRead=clientChannel.read(buffer);
                 if(bytesRead>0){
                     buffer.flip();
                     String msg = new String(buffer.array(),0,buffer.limit());
                     System.out.println("Received:"+ msg);
                     buffer.clear();
                     buffer.put("Hello Client".getBytes());
                     buffer.flip();
                     clientChannel.write(buffer);

                 }
                clientChannel.close();
                 System.out.println("Client disconnected");
            }
        }
    }
}
