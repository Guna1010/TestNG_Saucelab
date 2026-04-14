package tests;

import org.testng.Assert;
import org.testng.annotations.*;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductPage;
import utils.ExcelUtil;

@Listeners(listeners.TestListener.class)
public class SauceTest extends BaseTest {

	String path = System.getProperty("user.dir") + "/src/test/java/testdata/LoginData.xlsx";

    @Test
    public void loginTest() {

        String user = ExcelUtil.getCellData(path, "Sheet1", 1, 0);
        String pass = ExcelUtil.getCellData(path, "Sheet1", 1, 1);

        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
    }

    @Test
    public void productTest() {

        String user = ExcelUtil.getCellData(path, "Sheet1", 1, 0);
        String pass = ExcelUtil.getCellData(path, "Sheet1", 1, 1);

        LoginPage login = new LoginPage(driver);
        login.login(user, pass);

        ProductPage product = new ProductPage(driver);
        product.openProduct();

        Assert.assertEquals(product.getBackButtonText(), "Back to products");
    }
}