package vodafone.gui.pages;

import org.openqa.selenium.By;
import vodafone.utils.core.DriverFactory;
import vodafone.utils.elements.ElementActions;

public class ProductPage {

    private final By addToCartBtn = By.xpath("//button[contains(.,'Add to Cart')]");

    public void addToCart() {
        ElementActions.click(addToCartBtn, DriverFactory.getDriver());
    }
}
