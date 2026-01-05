package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestSearchTests extends BaseTest {

    private WebElement findSearchBox(WebDriverWait wait) {

        By[] candidates = new By[] {
                By.cssSelector("input[type='search']"),
                By.cssSelector("input[placeholder*='Search']"),
                By.cssSelector("input[aria-label*='Search']"),
                By.cssSelector("input[name='searchBoxInput']"),
                By.cssSelector("input[data-test-id*='search']"),
                By.cssSelector("input")
        };

        for (By by : candidates) {
            try {
                WebElement el = wait.until(ExpectedConditions.presenceOfElementLocated(by));
                if (el.isDisplayed() && el.isEnabled()) return el;
            } catch (TimeoutException ignored) { }
        }
        throw new NoSuchElementException("Could not find a visible search input.");
    }

    @Test
    void searchShowsResultsForCommonKeyword() {
        driver.get("https://www.pinterest.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement search = findSearchBox(wait);
        search.click();
        search.sendKeys("recipe");
        search.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search"));
        assertTrue(driver.getCurrentUrl().toLowerCase().contains("search"));
    }

    @Test
    void searchHandlesNonsenseQuery() {
        driver.get("https://www.pinterest.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement search = findSearchBox(wait);
        search.click();
        search.sendKeys("asdjklqweqwezz");
        search.sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.urlContains("search"));
        assertTrue(driver.getCurrentUrl().toLowerCase().contains("search"));
    }
}
