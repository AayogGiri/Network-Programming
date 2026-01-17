import com.sun.net.httpserver.Headers;

import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.stream.Stream;

public class SpecificHeader {
    public static void main(String[] args) {
        try {
            String resource = "https://crunchify.com/simple-way-to-get-http-response-header-in-java/";
            URL url = new URL(resource);


            URLConnection conn = url.openConnection();
            InputStream stream = conn.getInputStream();

            int i;
            while((i=stream.read())!=-1){
                System.out.print((char)i);
            }
            stream.close();
//            String contentType = conn.getHeaderField("ContentType");
//            String transferEncoding = conn.getHeaderField("TransferEncoding");
//            String lastModified = conn.getHeaderField("Last modifier");
//            System.out.println(contentType);
//            System.out.println(transferEncoding);
//            System.out.println(lastModified);



        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
