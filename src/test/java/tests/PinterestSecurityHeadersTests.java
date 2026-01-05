package tests;

import org.junit.jupiter.api.Test;

import javax.net.ssl.HttpsURLConnection;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestSecurityHeadersTests {

    @Test
    void homepageHasHstsOrCspHeader() throws Exception {
        URL url = new URL("https://www.pinterest.com/");
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);
        conn.connect();

        String hsts = conn.getHeaderField("Strict-Transport-Security");
        String csp  = conn.getHeaderField("Content-Security-Policy");
        int status = conn.getResponseCode();

        assertTrue(status >= 200 && status < 400, "Expected 2xx/3xx response but got: " + status);


        assertTrue(
                (hsts != null && !hsts.isBlank()) || (csp != null && !csp.isBlank()),
                "Expected HSTS or CSP header to exist. HSTS=" + hsts + " CSP=" + csp
        );
    }

    @Test
    void homepageDoesNotAllowFramingOrHasFrameProtection() throws Exception {
        URL url = new URL("https://www.pinterest.com/");
        HttpsURLConnection conn = (HttpsURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(10000);
        conn.setReadTimeout(10000);
        conn.connect();

        String xfo = conn.getHeaderField("X-Frame-Options");
        String csp = conn.getHeaderField("Content-Security-Policy");


        boolean ok =
                (xfo != null && !xfo.isBlank()) ||
                        (csp != null && csp.toLowerCase().contains("frame-ancestors"));

        assertTrue(ok, "Expected clickjacking protection via X-Frame-Options or CSP frame-ancestors.");
    }
}

