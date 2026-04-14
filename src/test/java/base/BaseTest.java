package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

import utils.DriverFactory;

public class BaseTest {

    protected static WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = DriverFactory.initDriver();
        driver.get("https://www.saucedemo.com/");
    }

    public static WebDriver getDriver() {
        return driver;
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}