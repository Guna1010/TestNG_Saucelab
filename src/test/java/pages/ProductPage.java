package pages;

import org.openqa.selenium.*;

public class ProductPage {

    WebDriver driver;

    By product = By.xpath("//div[text()='Sauce Labs Backpack']");
    By backBtn = By.id("back-to-products");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

	public void openProduct() {
        driver.findElement(product).click();
    }

    public String getBackButtonText() {
        return driver.findElement(backBtn).getText();
    }
}