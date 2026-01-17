import java.net.URL;
import java.net.URLConnection;

public class getkeyheader {


    public static void main(String[] args) throws Exception{
        String resource = "http://google.com";
        URL url = new URL(resource);
        URLConnection com = url.openConnection();
        System.out.println(com.getHeaderField(6));
        for (int i = 1;; i++) {
            String headerField = com.getHeaderFieldKey(i);
            if(headerField == null){
                break;
            }
            System.out.println(i+":"+com.getHeaderField(i));

        }

    }
}
