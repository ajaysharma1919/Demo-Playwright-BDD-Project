package steps;

import factory.PlaywrightFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.nio.file.Paths;

public class Hooks {
    
    @Before
    public void setup() {
        PlaywrightFactory.initBrowser("chromium");
    }

    @After
    public void tearDown(Scenario scenario) {
        // Capture screenshot if the scenario fails
        if (scenario.isFailed()) {
            String screenshotName = scenario.getName().replaceAll(" ", "_");
            byte[] sourcePath = PlaywrightFactory.getPage().screenshot(new com.microsoft.playwright.Page.ScreenshotOptions()
                .setPath(Paths.get("target/screenshots/" + screenshotName + ".png"))
                .setFullPage(true));
            
            // Attach it to the Cucumber HTML Report
            scenario.attach(sourcePath, "image/png", screenshotName);
        }
        
        PlaywrightFactory.getPage().context().browser().close();
    }
}