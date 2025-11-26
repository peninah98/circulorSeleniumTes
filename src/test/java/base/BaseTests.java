package base;

import org.example.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseTests {

    protected WebDriver driver;
    protected String baseUrl = "https://circulor.com/";
    protected HomePage homePage;

    @BeforeClass
    public void setUp() {
        Logger.getLogger("org.openqa.selenium").setLevel(Level.SEVERE);
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");

        driver = new ChromeDriver();
        driver.get(baseUrl);
        homePage = new HomePage(driver);
    }

    @BeforeMethod
    public void goToHomePage() {
        driver.get(baseUrl);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static void main(String[] args) {
        BaseTests base = new BaseTests();
        base.setUp();
        System.out.println("Browser opened at: " + base.baseUrl);
        base.tearDown();
        System.out.println("Browser closed.");
    }
}
