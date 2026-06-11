package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
           // for keyboard keys like ESCAPE, ARROW_RIGHT
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;
 
import java.io.File;  
/**
 * SpecialInputsTest.java
 *
 * COVERS:
 *   - Date Picker   (calendar input — handled via sendKeys)
 *   - File Upload   (type="file" input — trick: use sendKeys, not click)
 *   - Slider        (type="range" input — use Keys.ARROW_RIGHT/LEFT)*/

public class SpecialInputsTest extends BaseTest {
	 
   
	@Test(priority = 1, description = "Select date picker 1, date picker 2 and date range")
	public void testDateRangePicker() {

	    System.out.println("\n========== TEST 1: Date Pickers ==========");

	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    // Date Picker 1
	    WebElement datePicker1 = driver.findElement(By.id("datepicker"));
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", datePicker1);
	    js.executeScript("arguments[0].value='06/06/2026';", datePicker1);

	    Assert.assertEquals(datePicker1.getAttribute("value"), "06/06/2026");
	    System.out.println("Date Picker 1 selected");

	    // Date Picker 2
	    WebElement datePicker2 = driver.findElement(By.id("txtDate"));
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", datePicker2);
	    js.executeScript("arguments[0].value='09/06/2026';", datePicker2);

	    Assert.assertEquals(datePicker2.getAttribute("value"), "09/06/2026");
	    System.out.println(" Date Picker 2 selected");

	    // Date Picker 3 - Range
	    WebElement fromDate = driver.findElement(By.xpath("(//input[@type='date'])[1]"));
	    WebElement toDate = driver.findElement(By.xpath("(//input[@type='date'])[2]"));

	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", fromDate);
	    js.executeScript("arguments[0].value='2026-06-06';", fromDate);
	    js.executeScript("arguments[0].value='2026-06-09';", toDate);

	    WebElement submitBtn = driver.findElement(By.xpath("//button[text()='Submit']"));
	    submitBtn.click();

	    pause();

	    Assert.assertEquals(fromDate.getAttribute("value"), "2026-06-06");
	    Assert.assertEquals(toDate.getAttribute("value"), "2026-06-09");

	    WebElement resultText = driver.findElement(
	            By.xpath("//*[contains(text(),'You selected a range')]"));

	    Assert.assertTrue(resultText.isDisplayed(),
	            "Date range message should be displayed!");

	    System.out.println("Date Picker 3 range selected successfully");
	}
	
	
	@Test(priority = 2, description = "Upload a file using the file input element")
	public void testFileUpload() {

	    System.out.println("\n========== TEST 2: File Upload ==========");

	    WebElement fileInput =
	            driver.findElement(By.id("singleFileInput"));

	    String filePath;

	    try {
	        File tempFile =
	                File.createTempFile("selenium_test_upload", ".txt");

	        tempFile.deleteOnExit();

	        filePath = tempFile.getAbsolutePath();

	    } catch (Exception e) {

	        filePath =
	                System.getProperty("user.home")
	                        + File.separator
	                        + "Desktop"
	                        + File.separator
	                        + "test.txt";
	    }

	    fileInput.sendKeys(filePath);
	    pause();

	    WebElement uploadBtn =
	            driver.findElement(
	                    By.xpath("//button[text()='Upload Single File']"));

	    uploadBtn.click();
	    pause();

	    System.out.println(" File upload triggered");

	    // Success message
	    WebElement successMessage =
	            driver.findElement(By.id("singleFileStatus"));

	    String messageText =
	            successMessage.getText();

	    System.out.println("   Upload message → " + messageText);

	    Assert.assertTrue(
	            messageText.contains("selected")
	                    || messageText.contains("uploaded"),
	            "Success message not displayed after upload!");

	    System.out.println(" File uploaded successfully");
	}
	
	
	@Test(priority = 3, description = "Upload multiple files")
	public void testMultipleFileUpload() {

	    System.out.println("\n========== TEST 4: Multiple File Upload ==========");

	    WebElement multipleFileInput =
	            driver.findElement(By.id("multipleFilesInput"));

	    try {
	        File file1 = File.createTempFile("file_one", ".txt");
	        File file2 = File.createTempFile("file_two", ".txt");

	        file1.deleteOnExit();
	        file2.deleteOnExit();

	        String files =
	                file1.getAbsolutePath()
	                        + "\n"
	                        + file2.getAbsolutePath();

	        multipleFileInput.sendKeys(files);
	        pause();

	        WebElement uploadBtn =
	                driver.findElement(By.xpath("//button[text()='Upload Multiple Files']"));

	        uploadBtn.click();
	        pause();

	        WebElement status =
	                driver.findElement(By.id("multipleFilesStatus"));

	        String message = status.getText();
	        System.out.println("   Upload message → " + message);

	        Assert.assertFalse(message.isEmpty(),
	                "Multiple file upload message should be displayed!");

	        System.out.println(" Multiple files uploaded successfully");

	    } catch (Exception e) {
	        Assert.fail("Multiple file upload failed: " + e.getMessage());
	    }
	}
 
    
	@Test(priority = 4, description = "Move the slider using drag and drop")
	public void testSlider() {

	    System.out.println("\n========== TEST 3: Slider ==========");

	    WebElement slider = driver.findElement(
	            By.xpath("(//span[contains(@class,'ui-slider-handle')])[2]"));

	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("arguments[0].scrollIntoView({block:'center'});", slider);

	    pause();

	    Actions actions = new Actions(driver);

	    actions.clickAndHold(slider)
	           .moveByOffset(80, 0)
	           .release()
	           .perform();

	    pause();

	    Assert.assertTrue(slider.isDisplayed(),
	            "Slider should be visible after performing drag action!");

	    System.out.println("Slider drag action performed successfully");
	}
}
