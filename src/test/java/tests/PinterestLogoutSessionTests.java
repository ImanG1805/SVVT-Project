package tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestLogoutSessionTests extends BaseTest {

    @Test
    void unauthenticatedUserHasNoActiveSession() {

        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        String url = driver.getCurrentUrl().toLowerCase();
        String page = driver.getPageSource().toLowerCase();


        boolean isLoggedOut =
                !url.contains("/home")
                        && (page.contains("prijavite")
                        || page.contains("log in")
                        || page.contains("sign up")
                        || page.contains("registrirajte"));

        assertTrue(isLoggedOut,
                "Expected user to be logged out with no active session.");
    }

    @Test
    void protectedPageRedirectsToLoginWhenLoggedOut() {
        driver.get("https://www.pinterest.com/settings/");
        dismissOverlaysIfPresent();

        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();

        boolean looksLikeLoginGate =
                url.contains("login")
                        || url.contains("accounts")
                        || src.contains("prijavite")
                        || src.contains("registrirajte")
                        || src.contains("log in")
                        || src.contains("sign up")
                        || src.contains("password")
                        || src.contains("lozink");

        assertTrue(
                looksLikeLoginGate,
                "Expected login gate (redirect or login prompt) when accessing settings logged out. URL=" + url
        );
    }

}
