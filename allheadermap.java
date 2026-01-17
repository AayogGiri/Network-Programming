import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class allheadermap {
    public static void main(String[] args) {
        try {
            String resource = "https://bytecodealliance.org";
            URL url = new URL(resource);
            URLConnection urc = url.openConnection();
            Map<String, List<String>>headerfields = urc.getHeaderFields();

            Set<String> keys = headerfields.keySet();

            for (String key : keys) {
                List<String> values = headerfields.get(key);
                System.out.println(key + ":");
                for (String value : values) {
                    System.out.print(value + "\t");
                }
                System.out.println();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
