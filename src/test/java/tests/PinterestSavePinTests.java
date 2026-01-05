package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.fail;

public class PinterestSavePinTests extends BaseTest {

    @Test
    void savingPinWhileLoggedOutTriggersLoginGate_reportFlow() {
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            By pinLink = By.cssSelector("a[href*='/pin/']");
            wait.until(ExpectedConditions.presenceOfElementLocated(pinLink));

            WebElement pin = driver.findElements(pinLink).stream()
                    .filter(WebElement::isDisplayed)
                    .findFirst()
                    .orElseThrow(() -> new NoSuchElementException("No visible Pins found on homepage."));

            try {
                pin.click();
            } catch (ElementClickInterceptedException e) {

                fail("FAIL: Pin click was blocked by a modal/overlay (ElementClickIntercepted). " +
                        "This still indicates login/registration gate. " +
                        "Details: " + e.getMessage());
            }

            dismissOverlaysIfPresent();


            WebElement save = firstVisible(
                    By.xpath("//button[contains(.,'Save')]"),
                    By.xpath("//button[contains(.,'Spremi')]"),
                    By.cssSelector("button[data-test-id*='save']")
            );

            try {
                save.click();
            } catch (ElementClickInterceptedException e) {
                fail("FAIL: Save click was blocked by a modal/overlay (ElementClickIntercepted). " +
                        "This still indicates login is required. " +
                        "Details: " + e.getMessage());
            }

            fail("FAIL (by design): Test flow reached Save click without being blocked. " +
                    "Update report/status if this starts passing.");

        } catch (TimeoutException | NoSuchElementException e) {
            fail("FAIL: Could not perform 'click any visible Pin' on homepage (no Pin elements found or page gated). " +
                    "User still cannot save without login, but automation cannot reach the Save action. " +
                    "Details: " + e.getMessage());
        }
    }
}
