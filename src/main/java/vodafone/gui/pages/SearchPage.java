package vodafone.gui.pages;

import org.openqa.selenium.By;
import vodafone.utils.core.DriverFactory;
import vodafone.utils.elements.ElementActions;

public class SearchPage {

    private final By searchBox = By.id("search-bar");
    private final By searchBtn = By.cssSelector("button[type='submit']");

    public void searchAndAddProduct(String name) {
        ElementActions.type(searchBox, DriverFactory.getDriver(), name);
        ElementActions.click(searchBtn, DriverFactory.getDriver());

        By result = By.xpath("//h3[contains(text(),'" + name + "')]");
        ElementActions.click(result, DriverFactory.getDriver());

        By addBtn = By.xpath("//button[contains(.,'Add to Cart')]");
        ElementActions.click(addBtn, DriverFactory.getDriver());
    }
}
