package stepDefinitions;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hooks{

    public static WebDriver driver;

   @Before
    public void setUp() {
        driver= new ChromeDriver();
        driver.manage().window().maximize();
        System.out.println("Browser launched from Hooks");

    }
    @After
    public void tearDown() {
        // This will run AFTER each Scenario
        if (driver != null) {
            driver.quit();
            System.out.println("Browser closed from Hooks");
        }
    }

}
