package tests;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestSecurityChecks extends BaseTest {

    @Test
    void httpRedirectsToHttps() throws InterruptedException {
        driver.get("http://www.pinterest.com/");


        Thread.sleep(2000);

        String currentUrl = driver.getCurrentUrl().toLowerCase();

        assertTrue(
                currentUrl.startsWith("https://"),
                "Expected HTTPS redirect but got: " + currentUrl
        );
    }
}
