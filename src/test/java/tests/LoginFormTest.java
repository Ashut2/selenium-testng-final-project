package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

/**
 * Test Scenario: Form Input + Button Click Validation
 * Target: https://the-internet.herokuapp.com/login
 *
 * Steps:
 *  1. Navigate to the login page.
 *  2. Enter valid username and password into the form fields.
 *  3. Click the login button.
 *  4. Verify the success message and that we landed on the secure page.
 *
 * Also includes a negative test with invalid credentials to verify
 * proper error handling/validation messages.
 */
public class LoginFormTest extends BaseTest {

    private static final String LOGIN_URL = "https://the-internet.herokuapp.com/login";

    @Test
    public void testValidLogin() {
        driver.get(LOGIN_URL);
        takeScreenshot("01_login_page_loaded");

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        username.sendKeys("tomsmith");
        password.sendKeys("SuperSecretPassword!");
        takeScreenshot("02_login_form_filled");

        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        WebElement flashMessage = driver.findElement(By.id("flash"));
        assertTrue(flashMessage.getText().contains("You logged into a secure area"),
                "Expected success message after valid login");
        assertTrue(driver.getCurrentUrl().contains("/secure"),
                "Expected to be redirected to the secure area");
        takeScreenshot("03_login_success_secure_page");
    }

    @Test
    public void testInvalidLoginShowsError() {
        driver.get(LOGIN_URL);

        WebElement username = driver.findElement(By.id("username"));
        WebElement password = driver.findElement(By.id("password"));
        username.sendKeys("wrongUser");
        password.sendKeys("wrongPassword");
        takeScreenshot("04_invalid_login_form_filled");

        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        WebElement flashMessage = driver.findElement(By.id("flash"));
        assertTrue(flashMessage.getText().contains("Your username is invalid"),
                "Expected error message for invalid username");
        takeScreenshot("05_invalid_login_error_message");
    }
}
