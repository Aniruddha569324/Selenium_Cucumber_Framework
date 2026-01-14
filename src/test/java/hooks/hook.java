package hooks;

import factory.BrowserFactory;
import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Parameters;
import utility.Constants;

public class hook {

    public WebDriver driver;

    @Before
    public void setUp() {

        String browser = System.getProperty(Constants.BROWSER, "chrome");
        WebDriver driver = BrowserFactory.createDriver(browser);
        DriverFactory.setDriver(driver);
    }

    @After
    public void tearDown(Scenario scenario) {

        if (DriverFactory.getDriver() != null) {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(screenshot, "image/png", "Failure Screenshot");
            }
            DriverFactory.getDriver().quit();
        }
        DriverFactory.unload();
    }
}
