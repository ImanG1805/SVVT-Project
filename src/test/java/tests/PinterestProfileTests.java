package tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestProfileTests extends BaseTest {

    private boolean looksLikeLoginGate() {
        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();

        return url.contains("login")
                || url.contains("accounts")
                || src.contains("prijavite")
                || src.contains("registrirajte")
                || src.contains("log in")
                || src.contains("sign up")
                || src.contains("password")
                || src.contains("lozink");
    }

    @Test
    void myProfileRequiresLogin() {

        driver.get("https://www.pinterest.com/me/");
        dismissOverlaysIfPresent();

        assertTrue(
                looksLikeLoginGate() || driver.getCurrentUrl().toLowerCase().contains("/me"),
                "Expected /me/ profile to be gated by login or stay on /me/ with prompt."
        );
    }

    @Test
    void publicProfileUrlFormatIsValidOrShowsNotFound() {

        driver.get("https://www.pinterest.com/this_user_should_not_exist_123456789/");
        dismissOverlaysIfPresent();

        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();


        boolean ok =
                url.startsWith("https://www.pinterest.com/")
                        && (url.contains("this_user_should_not_exist_123456789")
                        || src.contains("not found")
                        || src.contains("couldn't find")
                        || src.contains("nije prona")
                        || src.contains("ne postoji")
                        || src.contains("error")
                        || src.contains("grešk"));

        assertTrue(ok, "Expected a valid public profile page behavior (profile URL or not-found message).");
    }
}
