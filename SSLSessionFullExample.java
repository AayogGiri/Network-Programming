import javax.net.ssl.*;
import java.io.*;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Arrays;

public class SSLSessionFullExample {
    public static void main(String[] args) {
        String host = "www.asmt.edu.com.np";
        int port = 4000;
        try {
            // Create SSL socket
            SSLSocketFactory factory = (SSLSocketFactory) SSLSocketFactory.getDefault();
            SSLSocket socket = (SSLSocket) factory.createSocket(host, port);

            // Start SSL handshake
            socket.startHandshake();

            // Get SSL session
            SSLSession session = socket.getSession();

            // 1getId()
            byte[] sessionId = session.getId();
            System.out.println("Session ID: " + Arrays.toString(sessionId));

            // 2getSessionContext()
            SSLSessionContext context = session.getSessionContext();
            System.out.println("Session Context: " + context);

            // 3getCreationTime()
            System.out.println("Creation Time: " + session.getCreationTime());

            // 4getLastAccessedTime()
            System.out.println("Last Accessed Time: " + session.getLastAccessedTime());

            // 5getCipherSuite()
            System.out.println("Cipher Suite: " + session.getCipherSuite());

            // 6getPeerHost()
            System.out.println("Peer Host: " + session.getPeerHost());

            // 7putValue()
            session.putValue("user", "student");
            session.putValue("role", "client");

            // 8getValue()
            System.out.println("User: " + session.getValue("user"));

            // 9getValueNames()
            System.out.println("Stored Keys:");
            for (String name : session.getValueNames()) {
                System.out.println(" - " + name);
            }
            session.removeValue("role");

            try {
                Certificate[] certs = session.getPeerCertificates();
                System.out.println("Server Certificates:");
                for (Certificate cert : certs) {
                    if (cert instanceof X509Certificate) {
                        System.out.println(((X509Certificate) cert).getSubjectX500Principal());
                    }
                }
            } catch (SSLPeerUnverifiedException e) {
                System.out.println("Peer not verified");
            }
            session.invalidate();
            System.out.println("Session invalidated");
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
