package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }

    protected void goHome() {
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();
    }


    protected void dismissOverlaysIfPresent() {

        try { driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE); } catch (Exception ignored) {}


        By[] closeCandidates = new By[] {
                By.xpath("//button[contains(.,'Accept')]"),
                By.xpath("//button[contains(.,'I agree')]"),
                By.xpath("//button[contains(.,'Got it')]"),
                By.xpath("//button[contains(.,'Close')]")
        };
        for (By by : closeCandidates) {
            try {
                WebElement btn = driver.findElement(by);
                if (btn.isDisplayed()) btn.click();
            } catch (Exception ignored) {}
        }
    }

    protected WebElement firstVisible(By... locators) {
        for (By by : locators) {
            try {
                WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(by));
                if (el.isDisplayed() && el.isEnabled()) return el;
            } catch (Exception ignored) {}
        }
        throw new NoSuchElementException("No visible element found for provided locators.");
    }

    protected boolean hasEnvCreds() {
        return System.getenv("PIN_EMAIL") != null && System.getenv("PIN_PASS") != null;
    }

    protected void loginIfPossible() {
        if (!hasEnvCreds()) return;

        String email = System.getenv("PIN_EMAIL");
        String pass = System.getenv("PIN_PASS");

        driver.get("https://www.pinterest.com/login/");
        dismissOverlaysIfPresent();

        WebElement emailBox = firstVisible(
                By.cssSelector("input[type='email']"),
                By.cssSelector("input[name='id']"),
                By.cssSelector("input[autocomplete='username']")
        );

        WebElement passBox = firstVisible(
                By.cssSelector("input[type='password']"),
                By.cssSelector("input[name='password']"),
                By.cssSelector("input[autocomplete='current-password']")
        );

        emailBox.clear();
        emailBox.sendKeys(email);
        passBox.clear();
        passBox.sendKeys(pass);

        WebElement loginBtn = firstVisible(
                By.xpath("//button[contains(.,'Log in')]"),
                By.xpath("//button[contains(.,'Continue')]"),
                By.cssSelector("button[type='submit']")
        );
        loginBtn.click();


        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
    }
}
