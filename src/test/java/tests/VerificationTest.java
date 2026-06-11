package tests;
 

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
 
import java.util.List;

/* COVERS:
	 *   - Page title verification
	 *   - Page URL verification
	 *   - Key elements are visible on the page (smoke check)
	 *   - Count of checkboxes on page*/

public class VerificationTest extends BaseTest {
	 
    
    
   
    @Test(priority = 1, description = "Verify the page title contains expected text")
    public void testPageTitle() {
        System.out.println("\n========== TEST 1: Page Title Verification ==========");
 
       
        String actualTitle = driver.getTitle();
        System.out.println("   Actual page title → " + actualTitle);
 
        Assert.assertNotNull(actualTitle, "Page title should not be null!");
        Assert.assertFalse(actualTitle.isEmpty(), "Page title should not be empty!");
 
        
        Assert.assertTrue(actualTitle.contains("Practice"),
                "Page title should contain 'Practice'! Actual: " + actualTitle);
 
        System.out.println(" Page title verified → " + actualTitle);
    }
 
    
    
    
    @Test(priority = 2, description = "Verify the current page URL matches the expected URL")
    public void testPageURL() {
        System.out.println("\n========== TEST 2: Page URL Verification ==========");
 
        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("   Current URL → " + currentUrl);
 
        
        Assert.assertNotNull(currentUrl, "URL should not be null!");
 
       
        Assert.assertTrue(currentUrl.contains("testautomationpractice"),
                "URL should contain 'testautomationpractice'! Actual: " + currentUrl);
 
       
        Assert.assertTrue(currentUrl.startsWith("https"),
                "URL should use HTTPS!");
 
        System.out.println(" Page URL verified → " + currentUrl);
    }
 
    
    
   
    @Test(priority = 3, description = "Verify key form elements are visible on the page")
    public void testKeyElementsVisible() {
        System.out.println("\n========== TEST 3: Key Elements Visibility ==========");
 
        
 
       
        WebElement nameField = driver.findElement(By.id("name"));
        Assert.assertTrue(nameField.isDisplayed(),
                "Name field should be visible!");
        Assert.assertTrue(nameField.isEnabled(),
                "Name field should be enabled (not disabled)!");
        System.out.println("✅ Name field → visible and enabled");
 
        
        WebElement emailField = driver.findElement(By.id("email"));
        Assert.assertTrue(emailField.isDisplayed(), "Email field should be visible!");
        System.out.println("✅ Email field → visible");
 
       
        WebElement countryDropdown = driver.findElement(By.id("country"));
        Assert.assertTrue(countryDropdown.isDisplayed(), "Country dropdown should be visible!");
        System.out.println("✅ Country dropdown → visible");
 
        
        WebElement datePicker = driver.findElement(By.id("datepicker"));
        Assert.assertTrue(datePicker.isDisplayed(), "Date picker should be visible!");
        System.out.println("✅ Date picker → visible");
 
        System.out.println("✅ All key elements are visible and interactable");
    }
 
    
    @Test(priority = 4, description = "Verify the page has exactly 7 day checkboxes")
    public void testCheckboxCount() {

        System.out.println("\n========== TEST 4: Checkbox Count Verification ==========");

        List<WebElement> dayCheckboxes = driver.findElements(
                By.xpath("//input[@type='checkbox' and contains(@id,'day')]"));

        int totalCheckboxes = dayCheckboxes.size();

        System.out.println("   Total day checkboxes found → " + totalCheckboxes);

        Assert.assertEquals(
                totalCheckboxes,
                7,
                "Page should contain exactly 7 day checkboxes!");

        long selectedCount = dayCheckboxes.stream()
                .filter(WebElement::isSelected)
                .count();

        Assert.assertEquals(
                selectedCount,
                0,
                "No day checkbox should be selected by default!");

        System.out.println(" Day checkbox count verified → Exactly 7 found");
    }
}
