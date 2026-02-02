
package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AddInventoryPage {    // Page Object Example: All locators + actions in ONE file

    WebDriver driver;
    WebDriverWait wait;

    public AddInventoryPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    By addInventoryBtn = By.xpath("//button[contains(.,'Add Inventory')]");
    By make = By.id("make");
    By model = By.id("model");
    By year = By.id("year");
    By price = By.id("price");
    By mileage = By.id("mileage");
    By submitBtn = By.xpath("//button[@type='submit']");

    public void addCar(String mk, String mdl, String yr, String pr, String mil) {
        wait.until(ExpectedConditions.elementToBeClickable(addInventoryBtn)).click();
        driver.findElement(make).sendKeys(mk);
        driver.findElement(model).sendKeys(mdl);
        driver.findElement(year).sendKeys(yr);
        driver.findElement(price).sendKeys(pr);
        driver.findElement(mileage).sendKeys(mil);
        driver.findElement(submitBtn).click();  //This method can now accept ANY car data
    }
}




