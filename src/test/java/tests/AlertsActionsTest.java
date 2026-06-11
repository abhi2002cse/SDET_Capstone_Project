package tests;
import org.openqa.selenium.Alert; 

import org.openqa.selenium.JavascriptExecutor;                    // for JavaScript alert popups
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;      // for complex mouse/keyboard events
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Set;
 
import java.time.Duration;
/*
 * AlertsActionsTest.java
 
 * COVERS:
 *   - Alert handling   (JavaScript alert popup → switchTo().alert())
 *   - Mouse Hover      (Actions.moveToElement)
 *   - Double Click     (Actions.doubleClick)
 *   - Drag and Drop    (Actions.dragAndDrop)*/

public class AlertsActionsTest extends BaseTest {
	 
    
	@Test(priority = 1)
	public void testSimpleAlert() {

	    WebElement simpleAlert =
	            driver.findElement(By.id("alertBtn"));

	    simpleAlert.click();

	    Alert alert = driver.switchTo().alert();

	    System.out.println("Alert Text: " + alert.getText());

	    alert.accept();

	    System.out.println("Simple Alert handled");
	}
	
	@Test(priority = 2)
	public void testConfirmationAlert() {

	    WebElement confirmAlert =
	            driver.findElement(By.id("confirmBtn"));

	    confirmAlert.click();

	    Alert alert = driver.switchTo().alert();

	    System.out.println("Confirmation Alert Text: "
	            + alert.getText());

	    alert.dismiss(); // Click Cancel

	    System.out.println("✅ Confirmation Alert handled");
	}
	
	@Test(priority = 3)
	public void testPromptAlert() {

	    WebElement promptAlert =
	            driver.findElement(By.id("promptBtn"));

	    promptAlert.click();

	    Alert alert = driver.switchTo().alert();

	    System.out.println("Prompt Alert Text: "
	            + alert.getText());

	    alert.sendKeys("Abhishek");

	    alert.accept();

	    System.out.println("✅ Prompt Alert handled");
	}
   
	
	@Test(priority = 4, description = "Hover over Point Me button and verify menu items")
	public void testMouseHover() {

	    System.out.println("\n========== TEST 2: Mouse Hover ==========");

	    WebElement pointMe =
	            driver.findElement(By.xpath("//button[text()='Point Me']"));

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", pointMe);

	    pause();

	    Actions actions = new Actions(driver);
	    actions.moveToElement(pointMe).perform();

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

	    WebElement mobiles = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//a[text()='Mobiles']")));

	    WebElement laptops = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//a[text()='Laptops']")));

	    Assert.assertTrue(mobiles.isDisplayed(),
	            "Mobiles option should be visible!");

	    Assert.assertTrue(laptops.isDisplayed(),
	            "Laptops option should be visible!");

	    System.out.println("✅ Mobiles menu visible");
	    System.out.println("✅ Laptops menu visible");
	    System.out.println("✅ Mouse hover verified successfully");
	}
 
    
	
    @Test(priority = 5, description = "Double click a button and verify the result text changes")
    public void testDoubleClick() {

        System.out.println("\n========== TEST 3: Double Click ==========");

        WebElement field1 = driver.findElement(By.id("field1"));
        WebElement field2 = driver.findElement(By.id("field2"));

        field1.clear();
        field1.sendKeys("Hello World");
        pause();

        WebElement copyButton =
                driver.findElement(By.xpath("//button[text()='Copy Text']"));

        Actions actions = new Actions(driver);

        actions.doubleClick(copyButton).perform();
        pause();

        Assert.assertEquals(
                field2.getAttribute("value"),
                "Hello World");

        System.out.println("✅ Double click copied text successfully");
    }
 
    
    @Test(priority = 6, description = "Drag an element from source and drop it onto the target")
    public void testDragAndDrop() {
        System.out.println("\n========== TEST 4: Drag and Drop ==========");
 
        
 
        Actions actions = new Actions(driver);
 
        WebElement source = driver.findElement(By.id("draggable"));
        WebElement target = driver.findElement(By.id("droppable"));
 
        String targetTextBefore = target.getText();
        System.out.println("   Target text BEFORE drop → " + targetTextBefore);
 
        // ---- METHOD 1: dragAndDrop (clean, works on most sites) ----
        actions.dragAndDrop(source, target).perform();
        System.out.println("   Drag and drop performed using Method 1");
 
        
        try { Thread.sleep(500); } catch (InterruptedException e) {}
 
        String targetTextAfter = target.getText();
        System.out.println("   Target text AFTER drop → " + targetTextAfter);


        Assert.assertTrue(
                targetTextAfter.contains("Dropped"),
                "Drag and Drop failed!");
        
    }
    
    
    @Test(priority = 7, description = "Click New Tab button and verify new tab opens")
    public void testNewTab() {

        System.out.println("\n========== TEST 5: New Tab ==========");

        String parentWindow = driver.getWindowHandle();

        WebElement newTabButton =
                driver.findElement(By.xpath("//button[text()='New Tab']"));

        newTabButton.click();
        pause();

        Set<String> allWindows = driver.getWindowHandles();

        Assert.assertTrue(allWindows.size() > 1,
                "New tab should open!");

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        System.out.println("   New Tab URL → " + driver.getCurrentUrl());

        Assert.assertFalse(driver.getCurrentUrl().isEmpty(),
                "New tab URL should not be empty!");

        driver.close();
        driver.switchTo().window(parentWindow);

        System.out.println("✅ New tab handled successfully");
    }
    
    @Test(priority = 8, description = "Click Popup Windows button and verify popup opens")
    public void testPopupWindow() {

        System.out.println("\n========== TEST 6: Popup Window ==========");

        String parentWindow = driver.getWindowHandle();

        WebElement popupButton =
                driver.findElement(By.xpath("//button[text()='Popup Windows']"));

        popupButton.click();
        pause();

        Set<String> allWindows = driver.getWindowHandles();

        Assert.assertTrue(allWindows.size() > 1,
                "Popup window should open!");

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }

        System.out.println("   Popup URL → " + driver.getCurrentUrl());

        Assert.assertFalse(driver.getTitle().isEmpty()
                        || driver.getCurrentUrl().isEmpty(),
                "Popup window should have title or URL!");

        driver.close();
        driver.switchTo().window(parentWindow);

        System.out.println("✅ Popup window handled successfully");
    }
}