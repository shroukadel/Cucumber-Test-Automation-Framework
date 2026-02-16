package Steps;

import Base.Base;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks extends Base {

    @After
    public void run_after_any_scenario(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) WD)
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failed Screenshot");
        }

        if (WD != null) {
            WD.quit();
        }
    }

    @Before
    public void run_before_any_scenario(){
        // da driver el 3arfna fi 'base class' bnst5dmo hena 34an 3amlen extend base
            launchBrowser();


    }
}

