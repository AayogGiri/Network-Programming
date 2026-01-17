import java.io.IOException;
import java.net.ServerSocket;
import java.util.logging.Logger;

public class RandomPart {

    private static Logger log= Logger.getLogger("request");
    public static void main(String[] args) {
        try{
            ServerSocket server=new ServerSocket(0);
            log.info("This server runs"+server.getLocalPort());
            server.close();

        } catch (IOException e) {
            log.info("information"+e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
