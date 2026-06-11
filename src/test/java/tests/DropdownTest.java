package tests;
 

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;   // SPECIAL IMPORT for dropdowns
import org.testng.Assert;
import org.testng.annotations.Test;
 
import java.util.List;
 
/*
 * DropdownTest.java
 
 * COVERS:
 *   - Country dropdown   (selectByVisibleText)
 *   - Colors dropdown    (selectByIndex)
 *   - Sorted List        (verify options are in alphabetical order)*/

public class DropdownTest extends BaseTest {
	 
   
    @Test(priority = 1, description = "Select 'India' from the Country dropdown")
    public void testCountryDropdown() {
        System.out.println("\n========== TEST 1: Country Dropdown ==========");
 
        
 
        
        WebElement countryElement = driver.findElement(By.id("country"));
 
        
        Select countrySelect = new Select(countryElement);
 
        countrySelect.selectByVisibleText("India");
 
        String selectedText = countrySelect.getFirstSelectedOption().getText();
        Assert.assertEquals(selectedText, "India",
                "Country dropdown should show 'India' as selected!");
        System.out.println("✅ Country selected → " + selectedText);
 
        int totalOptions = countrySelect.getOptions().size();
        System.out.println("   Total country options available: " + totalOptions);
    }
 
    
    @Test(priority = 2, description = "Select a color from the Colors dropdown by index")
    public void testColorsDropdown() {
        System.out.println("\n========== TEST 2: Colors Dropdown ==========");
 
      
        WebElement colorElement = driver.findElement(By.id("colors"));
        Select colorSelect = new Select(colorElement);
 
       
        System.out.println("   Available colors:");
        List<WebElement> allColors = colorSelect.getOptions();
        for (int i = 0; i < allColors.size(); i++) {
            System.out.println("   [" + i + "] " + allColors.get(i).getText());
        }
 
        
        colorSelect.selectByIndex(1);
 
        String selectedColor = colorSelect.getFirstSelectedOption().getText();
        Assert.assertFalse(selectedColor.isEmpty(),
                "A color should be selected!");
        System.out.println("✅ Color selected → " + selectedColor + " (index 1)");
 
        
    }
 
    
    @Test(priority = 3, description = "Verify sorted list dropdown options are in alphabetical order")
    public void testSortedListDropdown() {
        System.out.println("\n========== TEST 3: Sorted List Dropdown ==========");
 
        
 
        WebElement sortedElement = driver.findElement(By.id("animals"));
        Select sortedSelect = new Select(sortedElement);
 
        List<WebElement> options = sortedSelect.getOptions();
 
        System.out.println("   Options in sorted list:");
        for (WebElement option : options) {
            System.out.println("   - " + option.getText());
        }
 
        Assert.assertTrue(options.size() > 1,
                "Sorted list should have more than 1 option!");
 
        
        boolean isSorted = true;
        for (int i = 0; i < options.size() - 1; i++) {
            String current = options.get(i).getText().toLowerCase();
            String next    = options.get(i + 1).getText().toLowerCase();
 
            
            if (current.compareTo(next) > 0) {
                isSorted = false;
                System.out.println("   ❌ Not sorted: '" + current + "' comes after '" + next + "'");
                break;
            }
        }
 
        Assert.assertTrue(isSorted, "Sorted list options should be in alphabetical order!");
        System.out.println(" Sorted list verified — all options are in A-Z order");
 
        
        sortedSelect.selectByIndex(1);
        System.out.println(" Selected option → " + sortedSelect.getFirstSelectedOption().getText());
    }
}