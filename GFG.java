import java.net.CookieManager;
import java.net.CookiePolicy;

public class GFG {
    public static void main(String[] args) {

        CookieManager cookieManager = new CookieManager();


        cookieManager.setCookiePolicy(CookiePolicy.ACCEPT_NONE);


        System.out.println("Cookie policy for CookieManager is set to: " + CookiePolicy.ACCEPT_NONE);
    }
}

