package tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestAccessibilityTests extends BaseTest {

    @Test
    void htmlHasLanguageAttribute() {
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        WebElement html = driver.findElement(By.tagName("html"));
        String lang = html.getAttribute("lang");

        assertTrue(lang != null && !lang.isBlank(),
                "Expected <html> to have a non-empty lang attribute.");
    }

    @Test
    void pageHasMainHeadingOrTitle() {
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        String title = driver.getTitle();
        boolean hasTitle = title != null && !title.trim().isEmpty();

        boolean hasH1 = !driver.findElements(By.tagName("h1")).isEmpty();

        boolean hasAriaHeading = !driver.findElements(
                By.cssSelector("[role='heading'][aria-level='1']")
        ).isEmpty();

        assertTrue(hasH1 || hasAriaHeading || hasTitle,
                "Expected a main heading (h1/role=heading level 1) or at least a non-empty page title.");
    }

    @Test
    void buttonsHaveAccessibleName() {
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        List<WebElement> buttons = driver.findElements(By.tagName("button"));

        boolean foundAccessible = buttons.stream().anyMatch(b -> {
            String text = b.getText() == null ? "" : b.getText().trim();
            String aria = b.getAttribute("aria-label");
            String title = b.getAttribute("title");
            return !text.isEmpty()
                    || (aria != null && !aria.trim().isEmpty())
                    || (title != null && !title.trim().isEmpty());
        });

        assertTrue(foundAccessible,
                "Expected at least one button to have an accessible name (text/aria-label/title).");
    }

    @Test
    void focusMovesAfterTabKeyPress() {
        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        JavascriptExecutor js = (JavascriptExecutor) driver;


        WebElement body = driver.findElement(By.tagName("body"));
        body.click();

        String before = (String) js.executeScript(
                "return document.activeElement ? document.activeElement.tagName.toLowerCase() : 'none';"
        );

        body.sendKeys(Keys.TAB);

        String after = (String) js.executeScript(
                "return document.activeElement ? document.activeElement.tagName.toLowerCase() : 'none';"
        );


        assertTrue(!after.equals(before),
                "Expected focus to move after TAB. Before=" + before + " After=" + after);
    }
}
