package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestLoginTests extends BaseTest {

    private void openLoginPage() {
        driver.get("https://www.pinterest.com/login/");
        dismissOverlaysIfPresent();
    }

    @Test
    void loginRejectsEmptySubmit() {
        openLoginPage();


        firstVisible(
                By.cssSelector("button[type='submit']"),
                By.xpath("//button[contains(.,'Prijavite se')]"),
                By.xpath("//button[contains(.,'Log in')]")
        ).click();

        String src = driver.getPageSource().toLowerCase();


        assertTrue(
                src.contains("error") || src.contains("required") || src.contains("try again")
                        || src.contains("grešk") || src.contains("obavez") || src.contains("pogre"),
                "Expected validation/error message for empty login submit."
        );
    }

    @Test
    void loginRejectsInvalidCredentials() {
        openLoginPage();

        WebElement email = firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[name='id']"),
                By.cssSelector("input[autocomplete='username']"),
                By.cssSelector("input")
        );

        WebElement pass = firstVisible(
                By.cssSelector("input[type='password']"),
                By.cssSelector("input[name='password']"),
                By.cssSelector("input[autocomplete='current-password']")
        );

        email.clear();
        email.sendKeys("fake_user_12345@example.com");

        pass.clear();
        pass.sendKeys("WrongPassword!123");

        firstVisible(
                By.cssSelector("button[type='submit']"),
                By.xpath("//button[contains(.,'Prijavite se')]"),
                By.xpath("//button[contains(.,'Log in')]")
        ).click();

        String url = driver.getCurrentUrl().toLowerCase();
        String src = driver.getPageSource().toLowerCase();


        assertTrue(
                url.contains("login")
                        || src.contains("incorrect") || src.contains("wrong") || src.contains("try again")
                        || src.contains("error") || src.contains("grešk") || src.contains("pogre"),
                "Expected login to fail and show error / remain on login page."
        );
    }
}
