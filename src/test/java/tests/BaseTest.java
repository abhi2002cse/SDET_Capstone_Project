package tests;
 
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
	 
    protected WebDriver driver;
    protected static final String URL = "https://testautomationpractice.blogspot.com";
 
    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
 
        ChromeOptions options = new ChromeOptions();
        
 
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get(URL);
        pause();
 
        System.out.println("\n Browser opened → " + URL);
        System.out.println("   Running: " + this.getClass().getSimpleName());
    }
 
    public void pause() {
        try {
            Thread.sleep(2000); // 2 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("🔴 Browser closed → " + this.getClass().getSimpleName() + " done\n");
        }
    }
}