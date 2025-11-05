package vodafone.gui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import io.qameta.allure.Step;
import vodafone.utils.elements.ElementActions;
import vodafone.utils.core.DriverFactory;

public class HomePage {

    private final WebDriver driver = DriverFactory.getDriver();

    private final By productTitle = By.xpath("//h3[contains(text(),'{PRODUCT_NAME}')]");
    private final By homeUrl = By.xpath("//a[@href='/shop/home']");

    public HomePage(WebDriver driver) {
    }

    @Step("Launch Vodafone eShop homepage")
    public void launchHomePage() {
        driver.get("https://eshop.vodafone.com.eg/en/");
        ElementActions.waitForPageLoad(driver);
    }

    @Step("Select product by name: {productName}")
    public void selectProduct(String productName) {
        By productLocator = By.xpath("//h3[contains(text(),'" + productName + "')]");
        ElementActions.click(productLocator, driver);
    }

    @Step("Go back to homepage")
    public void goHome() {
        driver.navigate().to("https://eshop.vodafone.com.eg/en/");
    }
}
