import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.net.URLConnection;

public class URLConnectionPostExample {
    public static void main(String[] args) {
        try{
            URL url = new URL("https://httpbin.org/post\n");
            URLConnection conn = url.openConnection();
            System.out.println("URL: "+ conn.getURL());
            conn.setDoInput(true);
            conn.setDoOutput(true);
            conn.setUseCaches(false);
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            // Prepare POST data
            String postData = "name=John+Doe&email=john@example.com";
            // Write data to output stream
            OutputStreamWriter writer = new OutputStreamWriter(conn.getOutputStream());
            writer.write(postData);
            writer.flush();
            // Read response from server
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream())
            );
            System.out.println("--- Server Response ---");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            writer.close();
            reader.close();


        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}


