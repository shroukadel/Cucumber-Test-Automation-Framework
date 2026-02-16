package Steps;

import Base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static java.util.concurrent.TimeUnit.SECONDS;

public class LoginSteps extends Base {
    WebDriverWait wait = new WebDriverWait(WD, Duration.ofSeconds(20));


    @Given("User opens website and navigates to login page")
    public void User_opens_website_and_navigates_to_login_page() {
        //launchBrowser();
        WD.get("https://opensource-demo.orangehrmlive.com/");

    }

    @When("User enters credential {string} and {string}")
    public void User_enters_valid_credential(String email, String pass){
        //WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='username']")));
       // username.sendKeys(email);
        WD.findElement(By.name("username")).sendKeys(email);
        WD.findElement(By.name("password")).sendKeys(pass);
        WD.findElement(By.xpath("//button[@type='submit']")).click();
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    @Then("System redirects to Dashboard")
    public void System_redirects_to_Dashboard () {
        WebElement WelcomeHeader= WD.findElement(By.xpath("//h6[text()='Dashboard']"));
        Assert.assertEquals("Dashboard",WelcomeHeader.getText());
    }
   @Then("Error message should be displayed")
   public void Error_message_should_be_displayed(){
       WebElement ErrorMssg =WD.findElement(By.xpath("//p[text()='Invalid credentials']"));
       Assert.assertTrue(ErrorMssg.isDisplayed());


    }
}
