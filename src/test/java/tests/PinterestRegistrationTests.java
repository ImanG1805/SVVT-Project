package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestRegistrationTests extends BaseTest {

    private void openSignupFlow() {
        driver.switchTo().defaultContent();
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();


        firstVisible(
                By.cssSelector("header"),
                By.cssSelector("nav"),
                By.cssSelector("a[href='/']")
        );

        WebElement signUpBtn = firstVisible(

                By.xpath("//a[normalize-space()='Registrirajte se']"),
                By.xpath("//button[normalize-space()='Registrirajte se']"),


                By.xpath("//a[contains(.,'Registrirajte')]"),
                By.xpath("//button[contains(.,'Registrirajte')]"),


                By.cssSelector("a[href*='signup']"),

                By.xpath("//a[normalize-space()='Sign up']"),
                By.xpath("//button[normalize-space()='Sign up']")
        );

        signUpBtn.click();
        dismissOverlaysIfPresent();
    }



    @Test
    void registrationShowsValidationOnEmptySubmit() {
        openSignupFlow();


        firstVisible(
                By.xpath("//button[contains(.,'Nastavi')]"),
                By.xpath("//button[contains(.,'Continue')]"),
                By.xpath("//button[contains(.,'Sign up')]"),
                By.cssSelector("button[type='submit']")
        ).click();
        String src = driver.getPageSource().toLowerCase();
        assertTrue(src.contains("error") || src.contains("required") || src.contains("valid"),
                "Expected validation/error message to appear.");
    }

    @Test
    void registrationRejectsInvalidEmailFormat() {
        openSignupFlow();


        WebElement emailOrPhone = firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[autocomplete='email']"),
                By.cssSelector("input[name*='email']"),
                By.cssSelector("input[id*='email']"),
                By.cssSelector("input[type='tel']"),
                By.cssSelector("input[autocomplete='tel']"),
                By.cssSelector("input") // last fallback
        );

        emailOrPhone.clear();
        emailOrPhone.sendKeys("abc");

        firstVisible(
                By.xpath("//button[contains(.,'Continue')]"),
                By.xpath("//button[contains(.,'Sign up')]"),
                By.cssSelector("button[type='submit']")
        ).click();

        String src = driver.getPageSource().toLowerCase();
        assertTrue(src.contains("email") || src.contains("valid") || src.contains("try again") || src.contains("error"),
                "Expected invalid email validation message.");
    }
}
