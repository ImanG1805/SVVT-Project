package tests;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestLoginSessionTests extends BaseTest {

    @Test
    void accessingProfileWithoutLoginShowsLoginPrompt() {
        driver.get("https://www.pinterest.com/me/");
        dismissOverlaysIfPresent();

        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();

        assertTrue(
                url.contains("login")
                        || src.contains("log in")
                        || src.contains("prijavite")
                        || src.contains("sign up"),
                "Expected login prompt/redirect when opening /me/ while logged out. URL=" + url
        );
    }

    @Test
    void loginShowsErrorWithInvalidCredentials() {
        driver.get("https://www.pinterest.com/login/");
        dismissOverlaysIfPresent();

        firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[name='id']"),
                By.cssSelector("input[autocomplete='username']"),
                By.cssSelector("input")
        ).sendKeys("fake_user_12345@example.com");

        firstVisible(
                By.cssSelector("input[type='password']"),
                By.cssSelector("input[name='password']"),
                By.cssSelector("input[autocomplete='current-password']")
        ).sendKeys("WrongPassword!123");

        firstVisible(
                By.cssSelector("button[type='submit']"),
                By.xpath("//button[contains(.,'Prijavite se')]"),
                By.xpath("//button[contains(.,'Log in')]")
        ).click();

        String src = driver.getPageSource().toLowerCase();
        String url = driver.getCurrentUrl().toLowerCase();

        assertTrue(
                url.contains("login")
                        || src.contains("incorrect")
                        || src.contains("wrong")
                        || src.contains("try again")
                        || src.contains("pogre")
                        || src.contains("grešk")
                        || src.contains("error"),
                "Expected login failure message or still on login page."
        );
    }


    @Test
    void sessionPersistsAfterRefreshWhenLoggedIn() {
        Assumptions.assumeTrue(hasEnvCreds(), "Set PIN_EMAIL and PIN_PASS to run this test.");

        loginIfPossible();

        String urlBefore = driver.getCurrentUrl();
        driver.navigate().refresh();

        assertTrue(
                !driver.getCurrentUrl().toLowerCase().contains("/login"),
                "Expected to stay logged in after refresh. Before=" + urlBefore + " After=" + driver.getCurrentUrl()
        );
    }
}
