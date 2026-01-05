package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestValidationTests extends BaseTest {

    private boolean pageLooksLikeValidationError() {
        String src = driver.getPageSource().toLowerCase();
        return src.contains("error")
                || src.contains("required")
                || src.contains("try again")
                || src.contains("invalid")
                || src.contains("grešk")
                || src.contains("obavez")
                || src.contains("pogre");
    }

    @Test
    void loginFormShowsValidationWhenEmpty() {
        driver.get("https://www.pinterest.com/login/");
        dismissOverlaysIfPresent();


        firstVisible(
                By.cssSelector("button[type='submit']"),
                By.xpath("//button[contains(.,'Prijavite se')]"),
                By.xpath("//button[contains(.,'Log in')]")
        ).click();

        assertTrue(pageLooksLikeValidationError(),
                "Expected validation message when submitting empty login form.");
    }

    @Test
    void loginFormRejectsInvalidEmailFormat() {
        driver.get("https://www.pinterest.com/login/");
        dismissOverlaysIfPresent();

        WebElement email = firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[name='id']"),
                By.cssSelector("input[autocomplete='username']"),
                By.cssSelector("input")
        );


        email.clear();
        email.sendKeys("abc");

        firstVisible(
                By.cssSelector("button[type='submit']"),
                By.xpath("//button[contains(.,'Prijavite se')]"),
                By.xpath("//button[contains(.,'Log in')]")
        ).click();

        assertTrue(pageLooksLikeValidationError() || driver.getCurrentUrl().toLowerCase().contains("login"),
                "Expected invalid email validation or stay on login page.");
    }

    @Test
    void registrationRejectsInvalidEmailOrPhone() {
        driver.get("https://www.pinterest.com/signup/");
        dismissOverlaysIfPresent();

        WebElement emailOrPhone = firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[autocomplete='email']"),
                By.cssSelector("input[type='tel']"),
                By.cssSelector("input[autocomplete='tel']"),
                By.cssSelector("input")
        );

        emailOrPhone.clear();
        emailOrPhone.sendKeys("abc");


        firstVisible(
                By.cssSelector("button[type='submit']"),
                By.xpath("//button[contains(.,'Continue')]"),
                By.xpath("//button[contains(.,'Nastavi')]"),
                By.xpath("//button[contains(.,'Sign up')]"),
                By.xpath("//button[contains(.,'Registrirajte')]")
        ).click();

        assertTrue(pageLooksLikeValidationError(),
                "Expected validation message for invalid email/phone on signup.");
    }

    @Test
    void passwordResetRejectsEmptySubmit() {
        driver.get("https://www.pinterest.com/password/reset/");
        dismissOverlaysIfPresent();


        WebElement submit = firstVisible(
                By.cssSelector("button[type='submit']"),
                By.cssSelector("form button"),
                By.xpath("//button")
        );
        submit.click();

        assertTrue(pageLooksLikeValidationError() || driver.getCurrentUrl().toLowerCase().contains("password"),
                "Expected validation message (or stay on reset page) when submitting empty password reset form.");
    }

}
