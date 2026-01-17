import java.net.*;
import java.util.*;

public class CookiesManagerEx {
    public static void main(String[] args) {
        // Create a CookieManager instance
        CookieManager cookieManager = new CookieManager();
        CookieStore cookieStore = cookieManager.getCookieStore();

        // Create cookies
        HttpCookie cookieA = new HttpCookie("c1", "ram");
        HttpCookie cookieB = new HttpCookie("c2", "sita");
        HttpCookie cookieC = new HttpCookie("c3", "hari");

        // Create URIs
        URI uri1 = URI.create("https://test1.com/");
        URI uri2 = URI.create("https://test2.com/");

        // Add cookies to the store
        cookieStore.add(uri1, cookieA);
        cookieStore.add(uri2, cookieB);
        cookieStore.add(null, cookieC);

        // Print all cookies
        List<HttpCookie> cookieList = cookieStore.getCookies();
        System.out.println("Cookies list in CookieStore: " + cookieList);

        // Remove one cookie
        cookieStore.remove(uri1, cookieA);

        // Print remaining cookies
        List<HttpCookie> remainingCookieList = cookieStore.getCookies();
        System.out.println("Remaining cookies: " + remainingCookieList);

        // Uncomment this if you want to clear all cookies
        // cookieStore.removeAll();
        // System.out.println("After removing all cookies: " + cookieStore.getCookies());
    }
}
