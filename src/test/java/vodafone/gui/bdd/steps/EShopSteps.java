package vodafone.gui.bdd.steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import vodafone.gui.pages.*;
import vodafone.utils.core.DriverFactory;

public class EShopSteps {

    HomePage homePage = new HomePage(DriverFactory.getDriver());
    ProductPage productPage = new ProductPage();
    SearchPage searchPage = new SearchPage();
    CartPage cartPage = new CartPage();

    @Given("I launch the Vodafone eShop homepage")
    public void iLaunchTheVodafoneEshopHomepage() {
        homePage.launchHomePage();
    }

    @When("I select the first product {string}")
    public void iSelectTheFirstProduct(String productName) {
        homePage.selectProduct(productName);
    }

    @And("I add it to the cart")
    public void iAddItToTheCart() {
        productPage.addToCart();
    }

    @And("I go back to home")
    public void iGoBackToHome() {
        homePage.goHome();
    }

    @And("I select the second product {string}")
    public void iSelectTheSecondProduct(String productName) {
        homePage.selectProduct(productName);
    }

    @And("I search for {string} and add it to the cart")
    public void iSearchForAndAddItToTheCart(String productName) {
        searchPage.searchAndAddProduct(productName);
    }

    @Then("I should see {int} items in the cart")
    public void iShouldSeeItemsInTheCart(int expectedCount) {
        int actualCount = cartPage.getCartItemCount();
        Assert.assertEquals(actualCount, expectedCount,
                "Cart item count mismatch: expected " + expectedCount + " but found " + actualCount);
    }
}
