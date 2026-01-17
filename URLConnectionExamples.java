import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class URLConnectionExamples {
    public static void main(String[] args) {
        try {
            URL url = new URL("https://www.examples.com");
            URLConnection connection = url.openConnection();

            System.out.println("URL: " + connection.getURL());

            connection.setDoInput(true);
            System.out.println(connection.getDoInput());  // Missing parenthesis fixed

            connection.setDoOutput(false);

            long time = System.currentTimeMillis() - 24 * 60 * 60 * 1000;
            connection.setIfModifiedSince(time);

            System.out.println("If Modified Since: " + connection.getIfModifiedSince());

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            System.out.println("\n");
            String line;

            while ((line = reader.readLine()) != null) { // Error fixed (!= instead of ! =)
                System.out.println(line);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
