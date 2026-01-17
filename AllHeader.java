import java.net.HttpURLConnection;
import java.net.URL;

public class AllHeader {
    public static void main(String[] args) {
        try{
        URL url = new URL("http://bytecodealliance.org");
        HttpURLConnection huc = (HttpURLConnection)url.openConnection();
        for (int i = 1; i <=8 ; i++) {
            System.out.println(i+":"+huc.getHeaderField(i));
        }huc.disconnect();
    } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
