package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Test Scenario: Page Navigation + Link Validation
 * Target: https://the-internet.herokuapp.com/
 *
 * Steps:
 *  1. Load the homepage and verify the title/heading.
 *  2. Click the "Checkboxes" link and verify successful navigation
 *     to the correct page (URL + heading check).
 *  3. Navigate back to the homepage.
 *  4. Click the "Dropdown" link and verify navigation.
 */
public class NavigationAndLinksTest extends BaseTest {

    private static final String HOME_URL = "https://the-internet.herokuapp.com/";

    @Test
    public void testHomePageLoadsSuccessfully() {
        driver.get(HOME_URL);
        WebElement heading = driver.findElement(By.tagName("h1"));
        assertEquals(heading.getText(), "Welcome to the-internet");
        takeScreenshot("06_homepage_loaded");
    }

    @Test
    public void testNavigationViaCheckboxesLink() {
        driver.get(HOME_URL);

        WebElement checkboxesLink = driver.findElement(By.linkText("Checkboxes"));
        checkboxesLink.click();

        assertTrue(driver.getCurrentUrl().endsWith("/checkboxes"),
                "Expected URL to navigate to the checkboxes page");
        WebElement heading = driver.findElement(By.tagName("h3"));
        assertEquals(heading.getText(), "Checkboxes");
        takeScreenshot("07_navigated_to_checkboxes_page");
    }

    @Test
    public void testNavigationViaDropdownLink() {
        driver.get(HOME_URL);

        WebElement dropdownLink = driver.findElement(By.linkText("Dropdown"));
        dropdownLink.click();

        assertTrue(driver.getCurrentUrl().endsWith("/dropdown"),
                "Expected URL to navigate to the dropdown page");
        WebElement heading = driver.findElement(By.tagName("h3"));
        assertEquals(heading.getText(), "Dropdown List");
        takeScreenshot("08_navigated_to_dropdown_page");
    }
}
