package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/**
 * Test Scenario: Interactive UI Elements - Checkboxes, Dropdown (Select), Buttons
 *
 * Covers:
 *  1. Checkboxes page - toggling checkbox state (click/verify selected state).
 *  2. Dropdown page - selecting an option from a <select> element.
 *  3. Add/Remove Elements page - clicking a button dynamically adds
 *     an element to the DOM, and clicking "Delete" removes it.
 */
public class InteractiveElementsTest extends BaseTest {

    @Test
    public void testCheckboxToggle() {
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        List<WebElement> checkboxes = driver.findElements(By.cssSelector("#checkboxes input[type='checkbox']"));
        WebElement firstCheckbox = checkboxes.get(0);

        boolean initialState = firstCheckbox.isSelected();
        firstCheckbox.click();
        boolean afterClickState = firstCheckbox.isSelected();

        assertTrue(initialState != afterClickState, "Checkbox state should toggle after click");
        takeScreenshot("09_checkbox_toggled");
    }

    @Test
    public void testDropdownSelection() {
        driver.get("https://the-internet.herokuapp.com/dropdown");

        Select dropdown = new Select(driver.findElement(By.id("dropdown")));
        dropdown.selectByVisibleText("Option 2");

        assertEquals(dropdown.getFirstSelectedOption().getText(), "Option 2",
                "Expected 'Option 2' to be selected in the dropdown");
        takeScreenshot("10_dropdown_option_selected");
    }

    @Test
    public void testAddRemoveElementsButton() {
        driver.get("https://the-internet.herokuapp.com/add_remove_elements/");

        WebElement addButton = driver.findElement(By.xpath("//button[text()='Add Element']"));
        addButton.click();
        addButton.click();

        List<WebElement> deleteButtons = driver.findElements(By.className("added-manually"));
        assertEquals(deleteButtons.size(), 2, "Expected 2 elements to be added after clicking twice");
        takeScreenshot("11_elements_added_via_button");

        deleteButtons.get(0).click();
        List<WebElement> remainingButtons = driver.findElements(By.className("added-manually"));
        assertEquals(remainingButtons.size(), 1, "Expected 1 element to remain after deleting one");
        takeScreenshot("12_element_removed_via_button");
    }
}
