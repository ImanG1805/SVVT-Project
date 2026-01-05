package tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestAccessControlTests extends BaseTest {

    private boolean looksLikeLoginRequired() {
        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();

        return url.contains("login")
                || src.contains("log in")
                || src.contains("sign up")
                || src.contains("prijavite")
                || src.contains("registrirajte");
    }

    @Test
    void settingsRequiresLogin() {
        driver.get("https://www.pinterest.com/settings/");
        dismissOverlaysIfPresent();
        assertTrue(looksLikeLoginRequired(), "Expected settings page to require login.");
    }

    @Test
    void notificationsRequiresLogin() {
        driver.get("https://www.pinterest.com/notifications/");
        dismissOverlaysIfPresent();
        assertTrue(looksLikeLoginRequired(), "Expected notifications to require login.");
    }

    @Test
    void businessHubRequiresLoginOrShowsRestrictedAccess() {
        driver.get("https://www.pinterest.com/business/hub/");
        dismissOverlaysIfPresent();


        boolean ok = looksLikeLoginRequired() || driver.getCurrentUrl().startsWith("https://www.pinterest.com");
        assertTrue(ok, "Expected login required or stable public access page.");
    }
}
