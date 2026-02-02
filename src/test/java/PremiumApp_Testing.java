
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;


public class PremiumApp_Testing {

    public static void main(String[] args) throws InterruptedException {
 
        WebDriver driver;

        String browser = "chrome";   // change to: chrome | edge | firefox

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } 
        else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } 
        else if (browser.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        } 
        else {
            throw new RuntimeException("Browser not supported");
        }

     driver.manage().window().maximize();
      WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      driver.manage().window().maximize();

        driver.get("https://green-flamingo-854862.hostingersite.com/");

       wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Sign In']")
    )).click();

     wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='create a new account']")
    )).click();

      wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("name")
     )).sendKeys("Khurram Jehangiri");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
              By.id("email-address")
        )).sendKeys("k.jehangiri315@gmail.com");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("password")
        )).sendKeys("Welcome123");

        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']")
        )).click();
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[text()='New Cars']")
        )).click();
        
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));

    wait1.until(ExpectedConditions.invisibilityOfElementLocated(
         By.cssSelector("li[data-state='open']")
     ));
     WebElement addInventoryButton = wait.until(
    		    ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Add Inventory')]"))
    		);

    		addInventoryButton.click(); 
    		
    		WebElement make = driver.findElement(By.id("make"));
    		make.clear();
    		make.sendKeys("Tesla");	
    		
    		WebElement model = driver.findElement(By.id("model"));
    		model.clear();
    		model.sendKeys("Model Y");
    		
    		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));

    		// Locate the Year input field
    		WebElement yearField = wait2.until(
    		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='year']"))
    		);

    		// Clear and enter 2026
    		yearField.clear();
    		yearField.sendKeys("2026");
    		
    		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));

    		// Locate the Year input field
    		WebElement priceField = wait3.until(
    		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='price']"))
    		);

    		// Clear and enter 2026
    		priceField.clear();
    		priceField.sendKeys("59130");
    				
    		WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));

    		// Locate the Year input field
    		WebElement mileageField = wait4.until(
    		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='mileage']"))
    		);

    		mileageField.clear();
    		mileageField.sendKeys("53");
    		
    		
    	WebElement dropdownBtn = driver.findElement(
    		        By.xpath("//div[6]//button[1]//*[name()='svg']")
    	);
    		dropdownBtn.click();
    		
    		WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
    		WebElement evOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option'and normalize-space()='EV']")
    				)
    				);
    		evOption.click();

    	WebElement dropdownBtn1 = driver.findElement(
    		      By.xpath("//div[7]//button[1]//*[name()='svg']"));
    		      dropdownBtn1.click();
    		      
    		      WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
    	    		WebElement newOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option'and normalize-space()='New']")
    	    				)
    	    				);
    	    		newOption.click();
    	    		

    		WebElement colorField = wait4.until(
        		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='color']"))
        		);

        		colorField.clear();
        		colorField.sendKeys("Carbon Black Metallic");
        		
        		WebElement dropdownBtn2 = driver.findElement(
        		       By.xpath("//div[9]//button[1]//*[name()='svg']")
        		       );
        		dropdownBtn2.click();
        		
        		WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(10));
	    		WebElement automaticOption = wait7.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option'and normalize-space()='Automatic']")
	    				)
	    				);
	    		automaticOption.click();
	    		
        		
        		
        	WebElement dropdownBtn3 = driver.findElement(
         		    By.xpath("//div[10]//button[1]//*[name()='svg']")
         		     );
         	dropdownBtn3.click();
         	
         	WebDriverWait wait8 = new WebDriverWait(driver, Duration.ofSeconds(10));
    		WebElement electricOption = wait8.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option'and normalize-space()='Electric']")
    				)
    				);
    		electricOption.click();
    		
        		WebElement imageField = wait4.until(
            		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id = 'image']"))
            		);

            		imageField.clear();
            		imageField.sendKeys("https://www.tesla.com/modely/design?utm_source=chatgpt.com");
            		
            		
            		WebElement descriptionField = wait4.until(
                		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@id='description']"))
                		);
            		descriptionField.clear();
            		descriptionField.sendKeys("The 2026 Tesla Model Y (\"Juniper\" refresh) is a heavily updated, all-electric midsize SUV featuring a sleeker, more aerodynamic design with new wraparound LED lighting, improved cabin materials, and reduced noise. It offers roughly 305–357 miles of range, a 15.4-inch touchscreen, and a 3.3-second 0-60 mph time for the performance variant. ");
            		
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@type = 'submit']"))).click();	
        
        WebDriverWait wait9 = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement carbonblackButton = wait9.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//div[normalize-space()='Carbon Black Metallic']")));

        carbonblackButton.click();
        
        WebDriverWait wait10 = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement testDriveButton = wait10.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[text()='Request a Test Drive']")));

        testDriveButton.click();
        
        
        WebDriverWait wait11 = new WebDriverWait(driver, Duration.ofSeconds(15));

     // Wait for overlay to disappear if present
     try {
         wait11.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.grid.gap-1")));
     } catch (Exception e) {
         // ignore if not present
     }

     // Wait until button is click able
     WebElement button = wait11.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Get Financing Info']")));

     // Scroll into view
     ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
     Thread.sleep(300); // short wait

     // Click the button safely
     try {
         button.click();
     } catch (ElementClickInterceptedException e) {
         // fallback to JS click
         ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
     }

        
      WebDriverWait wait12 = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement financingBtn = wait12.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Get Financing Info']")));
                
                financingBtn.click();
           
        //Get Pre-Approved Form filling
        
                WebDriverWait waitt = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement nameField = waitt.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));
                nameField.sendKeys("Khurram Jehangiri"); 
                
                WebDriverWait wait14 = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement emailField = wait14.until(ExpectedConditions.visibilityOfElementLocated(By.id("email")));
                emailField.sendKeys("k.jehangiri315@gmail.com");  
	        
                WebDriverWait wait15 = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement phoneField = wait15.until(ExpectedConditions.visibilityOfElementLocated(By.id("phone")));
                phoneField.sendKeys("(703)703-7033");  
                
                WebDriverWait wait16 = new WebDriverWait(driver, Duration.ofSeconds(15));
                WebElement incomeField = wait16.until(ExpectedConditions.visibilityOfElementLocated(By.id("income")));
                incomeField.sendKeys("125000"); 
                
                // click new car
                wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[text()='New Cars']")
                )).click();
            		
            		// Search Tesla Car in search bar
                By searchBar = By.xpath("//input[contains(@placeholder,'Search by make')]");
                WebDriverWait wit = new WebDriverWait(driver, Duration.ofSeconds(12));

                WebElement searchInput = wit.until(
                        ExpectedConditions.visibilityOfElementLocated(searchBar)
                );

                // Type Tesla
                searchInput.clear();
                searchInput.sendKeys("Tesla");

                // Press ENTER to trigger search
                searchInput.sendKeys(Keys.ENTER);
                
                

    }    
        
}




















































































































