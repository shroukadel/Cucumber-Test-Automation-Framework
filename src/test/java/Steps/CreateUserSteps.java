package Steps;

import Base.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateUserSteps extends Base {
    LoginSteps loginSteps=new LoginSteps();
    WebDriverWait wait = new WebDriverWait(WD, Duration.ofSeconds(10));


    @Given("the user is on the Add User page")
    public void the_user_is_on_the_Add_User_page(){
        loginSteps.User_opens_website_and_navigates_to_login_page();
        loginSteps.User_enters_valid_credential(Base.prop.getProperty("Username"), Base.prop.getProperty("Password"));
        WD.findElement(By.xpath("//a[@href='/web/index.php/admin/viewAdminModule']")).click();
        WD.findElement(By.xpath("//div[@class='orangehrm-header-container']/button")).click();
        Base.Wait();

    }

    @When("user fills user data and clicks save")
    public void user_fills_user_data_and_clicks_save(){
        //User Role DDL
        WD.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[1]")).click();
        WD.findElement(By.xpath("(//div[@role='listbox']/div)[2]")).click();
        //Status DDL
        WD.findElement(By.xpath("(//div[@class='oxd-select-text-input'])[2]")).click();
        WD.findElement(By.xpath("(//div[@role='listbox']/div)[2]")).click();
        //Password field
        WD.findElement(By.xpath("(//input[@type='password'])[1]")).sendKeys("Test@123");
        //Confirm Password field
        WD.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Test@123");
        //Username field
        WD.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("userfox");
       //Employee name
        WebElement employeename= WD.findElement(By.xpath("//div[contains(@class,'oxd-autocomplete-wrapper')]/descendant::input"));
        employeename.sendKeys("a");
      //Option list
        wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//div[contains(@class,'oxd-autocomplete-dropdown')]")));

        //Select first option
        WebElement option = wait.until(ExpectedConditions
                .elementToBeClickable(By.xpath("//div[@role='option']/span")));

        option.click();

        //Save button
        WD.findElement(By.xpath("//div[contains(@class,'oxd-form-actions')]/button[@type='submit']")).click();

    }
    @Then("new user is added successfully with a successful message")
    public void new_user_is_added_successfully_with_a_successful_message(){

        WebElement SuccessMssg =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'oxd-toast-content') and contains(@class,'--success')]/descendant::p[text()='Successfully Saved']")));
        Assert.assertTrue(SuccessMssg.isDisplayed());
    }
}
