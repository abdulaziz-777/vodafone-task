package vodafone.gui.bdd.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import vodafone.utils.core.DriverFactory;
import vodafone.utils.core.DriverFactory.BrowserType;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.setDriver(BrowserType.CHROME);
    }

    @After
    public void teardown() {
        DriverFactory.quitDriver();
    }
}
