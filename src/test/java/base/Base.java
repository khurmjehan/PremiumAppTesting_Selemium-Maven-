package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class Base
{ // BaseTest: No Repetition here, All browser + wait logic lives in one place

    protected WebDriver driver;
    protected WebDriverWait wait;
    
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://green-flamingo-854862.hostingersite.com/");
    }

    @AfterClass
    public void tearDown() {
        driver.quit();   // No more repeating
        
    }
}



