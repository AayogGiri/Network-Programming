import javax.net.ssl.*;
import java.io.*;

public class SecureClient {

    public static void main(String[] args) {
        try {
            SSLSocketFactory factory =
                    (SSLSocketFactory) SSLSocketFactory.getDefault();

            try (SSLSocket socket =
                         (SSLSocket) factory.createSocket("localhost", 7000)) {

                PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true);

                out.println("Hello Secure Server");
                out.println("SSL communication successful");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
