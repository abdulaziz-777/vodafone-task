package vodafone.gui.pages;

import org.openqa.selenium.By;
import vodafone.utils.core.DriverFactory;
import vodafone.utils.elements.ElementActions;

public class CartPage {

    private final By cartIcon = By.xpath("//a[contains(@href,'cart')]");
    private final By cartItems = By.cssSelector(".cart-item");

    public int getCartItemCount() {
        ElementActions.click(cartIcon, DriverFactory.getDriver());
        return DriverFactory.getDriver().findElements(cartItems).size();
    }
}
