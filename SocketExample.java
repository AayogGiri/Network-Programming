
import java.io.IOException;
import java.net.Socket;

public class SocketExample {
    public static void main(String[] args) {
        try{
            Socket ss=new Socket("asm.edu.np",3306);
            System.out.println(ss.getInetAddress());
            System.out.println(ss.getLocalAddress());
            System.out.println(ss.getPort());
            System.out.println(ss.getLocalAddress());
            ss.setReuseAddress(true);
            ss.setTcpNoDelay(true);
            ss.setKeepAlive(true);
            ss.setSoLinger(true,10);
            ss.setSendBufferSize(182*1024);
            ss.setReceiveBufferSize(182*1024);
            ss.setTrafficClass(3*10);
            ss.setSoTimeout(3400000);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
