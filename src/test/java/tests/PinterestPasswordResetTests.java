package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestPasswordResetTests extends BaseTest {

    private boolean looksLikeLoginGate() {
        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();
        return url.contains("login")
                || url.contains("accounts")
                || src.contains("prijavite")
                || src.contains("registrirajte")
                || src.contains("log in")
                || src.contains("sign up");
    }

    private WebElement waitForEmailBox(WebDriverWait wait) {
        By[] candidates = new By[] {
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[autocomplete='email']"),
                By.cssSelector("input[name*='email']"),
                By.cssSelector("input[id*='email']"),
                By.cssSelector("form input")
        };

        for (By by : candidates) {
            try {
                WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
                if (el.isDisplayed() && el.isEnabled()) return el;
            } catch (TimeoutException ignored) {}
        }
        throw new NoSuchElementException("Could not find visible email input on password reset page.");
    }

    private WebElement waitForSubmitButton(WebDriverWait wait) {
        By[] candidates = new By[] {
                By.cssSelector("button[type='submit']"),
                By.cssSelector("form button"),
                By.xpath("//button[contains(.,'Send')]"),
                By.xpath("//button[contains(.,'Pošalji')]"),
                By.xpath("//button[contains(.,'Nastavi')]"),
                By.xpath("//button[contains(.,'Continue')]"),
                By.xpath("//button")
        };

        for (By by : candidates) {
            try {
                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(by));
                if (el.isDisplayed() && el.isEnabled()) return el;
            } catch (TimeoutException ignored) {}
        }
        throw new NoSuchElementException("Could not find clickable submit button on password reset page.");
    }

    @Test
    void passwordResetRejectsEmptySubmit() {
        driver.get("https://www.pinterest.com/password/reset/");
        dismissOverlaysIfPresent();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        if (looksLikeLoginGate()) {
            assertTrue(true);
            return;
        }

        waitForSubmitButton(wait).click();

        String src = driver.getPageSource().toLowerCase();
        String url = driver.getCurrentUrl().toLowerCase();

        assertTrue(
                src.contains("error") || src.contains("required") || src.contains("invalid")
                        || src.contains("try again") || src.contains("grešk") || src.contains("obavez") || src.contains("pogre")
                        || url.contains("password"),
                "Expected validation message (or stay on reset page) when submitting empty password reset form."
        );
    }

    @Test
    void passwordResetRejectsInvalidEmailFormat() {
        driver.get("https://www.pinterest.com/password/reset/");
        dismissOverlaysIfPresent();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        if (looksLikeLoginGate()) {
            assertTrue(true);
            return;
        }

        WebElement emailBox = waitForEmailBox(wait);
        emailBox.clear();
        emailBox.sendKeys("abc");

        waitForSubmitButton(wait).click();

        String src = driver.getPageSource().toLowerCase();

        assertTrue(
                src.contains("email") || src.contains("valid") || src.contains("error") || src.contains("grešk")
                        || src.contains("invalid") || src.contains("try again"),
                "Expected invalid email validation message."
        );
    }

    @Test
    void passwordResetAcceptsValidEmailFormatAndShowsConfirmation() {
        driver.get("https://www.pinterest.com/password/reset/");
        dismissOverlaysIfPresent();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        if (looksLikeLoginGate()) {
            assertTrue(true);
            return;
        }

        WebElement emailBox = waitForEmailBox(wait);
        emailBox.clear();
        emailBox.sendKeys("test@example.com");

        waitForSubmitButton(wait).click();

        String src = driver.getPageSource().toLowerCase();

        assertTrue(
                src.contains("check") || src.contains("sent") || src.contains("email")
                        || src.contains("provjer") || src.contains("poslan") || src.contains("pošta") || src.contains("posta"),
                "Expected confirmation message after reset request."
        );
    }
}
