package tests;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PinterestPerformanceSmokeTests extends BaseTest {

    @Test
    void homePageLoadsWithin10Seconds() {
        long start = System.currentTimeMillis();

        driver.get("https://www.pinterest.com/");
        dismissOverlaysIfPresent();

        long elapsed = System.currentTimeMillis() - start;
        assertTrue(elapsed < 10_000,
                "Expected Pinterest home page to load within 10 seconds. Took: " + elapsed + "ms");
    }

    @Test
    void searchPageLoadsWithin10Seconds() {
        long start = System.currentTimeMillis();

        driver.get("https://www.pinterest.com/search/pins/?q=recepti");
        dismissOverlaysIfPresent();

        long elapsed = System.currentTimeMillis() - start;
        assertTrue(elapsed < 10_000,
                "Expected Pinterest search page to load within 10 seconds. Took: " + elapsed + "ms");
    }
}
