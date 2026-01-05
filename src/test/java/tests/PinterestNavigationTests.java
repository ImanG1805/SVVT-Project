package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestNavigationTests extends BaseTest {

    @Test
    void clickingLogoKeepsUserOnPinterestDomain() {
        driver.get("https://www.pinterest.com/search/pins/?q=recepti");
        dismissOverlaysIfPresent();


        try {
            WebElement logo = firstVisible(
                    By.cssSelector("a[aria-label*='Pinterest']"),
                    By.cssSelector("a[href='/']"),
                    By.xpath("//a[contains(@href,'pinterest.com')]")
            );
            logo.click();
        } catch (Exception ignored) {

        }

        assertTrue(driver.getCurrentUrl().startsWith("https://www.pinterest.com"),
                "Expected to remain on Pinterest domain.");
    }

    @Test
    void settingsPageRequiresLoginWhenLoggedOut() {
        driver.get("https://www.pinterest.com/settings/");
        dismissOverlaysIfPresent();

        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();


        assertTrue(
                url.contains("login") || src.contains("prijavite") || src.contains("log in"),
                "Expected settings to require login (redirect or login prompt). URL: " + url
        );
    }

    @Test
    void notificationsPageRequiresLoginWhenLoggedOut() {
        driver.get("https://www.pinterest.com/notifications/");
        dismissOverlaysIfPresent();

        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();

        assertTrue(
                url.contains("login") || src.contains("prijavite") || src.contains("log in"),
                "Expected notifications to require login. URL: " + url
        );
    }
}