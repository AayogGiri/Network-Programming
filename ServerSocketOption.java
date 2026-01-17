import java.io.IOException;
import java.net.ServerSocket;
import java.util.logging.Logger;

public class ServerSocketOption {
    private static Logger log=Logger.getLogger("request");

    public static void main(String[] args) {
        try{
            ServerSocket ss=new ServerSocket(8080);
            ss.setReceiveBufferSize(45678);
            ss.setSoTimeout(122);
            ss.setReuseAddress(true);
            Thread.sleep(20000);


        } catch (IOException e) {
            log.warning("result"+e.getMessage());
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
