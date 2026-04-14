package stepdefs;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import pages.InventoryPage;
import com.robin.test.driver.DriverManager;

public class LoginSteps {

    // 初始化 Page 对象
    LoginPage loginPage = new LoginPage();
    InventoryPage inventoryPage;

    @Given("I am on the SauceDemo login page")
    public void i_am_on_the_sauce_demo_login_page() {
        DriverManager.getDriver().get("https://www.saucedemo.com/");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String user, String pwd) {
        loginPage.login(user, pwd);
    }

    @Then("I should see the products title {string}")
    public void i_should_see_the_products_title(String expectedTitle) {
        inventoryPage = new InventoryPage();
        Assert.assertEquals(inventoryPage.getTitle(), expectedTitle);
    }

    @Then("I should see an error message containing {string}")
    public void i_should_see_an_error_message_containing(String expectedError) {
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
    }

}