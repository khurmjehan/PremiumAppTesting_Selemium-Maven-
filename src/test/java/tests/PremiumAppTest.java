package tests;
import base.Base;
import pages.AddInventoryPage;
import utils.TestData;
import org.testng.annotations.Test;



public class PremiumAppTest extends Base {   //Test Class (Super Clean)

    @Test(dataProvider = "carData", dataProviderClass = TestData.class)
    public void addInventoryTest(String make, String model,
                                 String year, String price, String mileage) {

        AddInventoryPage inventory = new AddInventoryPage(driver, wait);
        inventory.addCar(make, model, year, price, mileage);
    }
}




