import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;

public class lastModified {
    public static void main(String[] args) {
        try{
            URL url = new URL("https://bytecodealliance.org");
            HttpURLConnection http = (HttpURLConnection) url.openConnection();
            http.setRequestMethod("HEAD");
            System.out.println(http.getLastModified());
            System.out.println(new Date(http.getLastModified()));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
