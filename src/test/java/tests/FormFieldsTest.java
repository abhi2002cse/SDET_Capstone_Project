package tests;

import org.openqa.selenium.By; 
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FormFieldsTest extends BaseTest {

    @Test(priority = 1, description = "Fill all text input fields with valid data")
    public void testTextFields() {
        System.out.println("\n========== TEST 1: Text Fields ==========");

        WebElement nameField = driver.findElement(By.id("name"));
        nameField.clear();
        nameField.sendKeys("Abhishek Kumar");
        pause(); // ADD HERE

        String nameValue = nameField.getAttribute("value");
        Assert.assertEquals(nameValue, "Abhishek Kumar",
                "Name field value mismatch!");
        System.out.println("✅ Name field → " + nameValue);

        WebElement emailField = driver.findElement(By.id("email"));
        emailField.clear();
        emailField.sendKeys("abhishek@wipro.com");
        pause(); 

        Assert.assertEquals(emailField.getAttribute("value"),
                "abhishek@wipro.com", "Email field value mismatch!");
        System.out.println("✅ Email field → " + emailField.getAttribute("value"));

        WebElement phoneField = driver.findElement(By.id("phone"));
        phoneField.clear();
        phoneField.sendKeys("9876543210");
        pause(); 

        Assert.assertEquals(phoneField.getAttribute("value"),
                "9876543210", "Phone field value mismatch!");
        System.out.println(" Phone field → " + phoneField.getAttribute("value"));

        WebElement addressField = driver.findElement(By.id("textarea"));
        addressField.clear();
        addressField.sendKeys("Sector 5, Wipro Tech Park\nPune, Maharashtra - 411057");
        pause();

        System.out.println(" Address (textarea) → filled successfully");
    }

    @Test(priority = 2, description = "Select Male radio button for Gender")
    public void testRadioButton() {
        System.out.println("\n========== TEST 2: Radio Buttons ==========");

        WebElement maleRadio = driver.findElement(
                By.xpath("//input[@type='radio' and @value='male']"));

        if (!maleRadio.isSelected()) {
            maleRadio.click();
            pause(); 
        }

        Assert.assertTrue(maleRadio.isSelected(),
                "Male radio button should be selected!");
        System.out.println("✅ Male radio button selected → " + maleRadio.isSelected());

        WebElement femaleRadio = driver.findElement(
                By.xpath("//input[@type='radio' and @value='female']"));

        Assert.assertFalse(femaleRadio.isSelected(),
                "Female radio should NOT be selected when Male is chosen!");
        System.out.println("✅ Female radio correctly NOT selected → " + femaleRadio.isSelected());
    }

    @Test(priority = 3, description = "Select Monday, Wednesday, Friday checkboxes")
    public void testCheckboxes() {
        System.out.println("\n========== TEST 3: Checkboxes ==========");

        String[] daysToSelect = {"monday", "wednesday", "friday"};

        for (String day : daysToSelect) {

            String xpath = "//input[@type='checkbox' and @value='" + day + "']";
            WebElement checkbox = driver.findElement(By.xpath(xpath));

            if (!checkbox.isSelected()) {
                checkbox.click();
                pause(); 
            }

            Assert.assertTrue(checkbox.isSelected(),
                    day + " checkbox should be selected!");
            System.out.println("✅ " + day + " checkbox → selected");
        }

        WebElement sunday = driver.findElement(
                By.xpath("//input[@type='checkbox' and @value='sunday']"));

        Assert.assertFalse(sunday.isSelected(),
                "Sunday should NOT be selected!");
        System.out.println("✅ Sunday correctly NOT selected");

        pause(); 
    }
}