package StepDefinition;

import Driver.DriverFactory;
import com.Automation.Pages.LoginPage;
import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginStepDefinitions {

    private WebDriver driver;
    private LoginPage loginPage;

    @Given("user validate login header")
    public void userValidateLoginHeader() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
    }

    @When("user enters username {string} and password {string}")
    public void userEntersUsernameAndPassword(String username, String password) {
        loginPage.enterUsernameAndPassword(username, password);
    }

    @And("user clicks on login button")
    public void userClicksOnLoginButton() {
        loginPage.clickLogin();
    }

    @Then("user should be navigated to dashboard page")
    public void userShouldBeNavigatedToDashboardPage() {
        Assert.assertTrue(loginPage.isDashboardDisplayed(),
                "User is NOT navigated to Dashboard");
    }
}
