package utils;
import org.testng.annotations.DataProvider;



public class TestData { // Data Provider (Run with different data)

    @DataProvider(name = "carData")
    public static Object[][] carData() {
        return new Object[][]{
            {"Tesla", "Model Y", "2026", "59130", "53"},
            {"BMW", "X5", "2024", "72000", "10"},
            {"Audi", "Q8", "2025", "68000", "5"}
        };
    }
}
