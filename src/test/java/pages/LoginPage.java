package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePages{
    private WebDriver driver;

    // 1. 元素定位 (就像 Java 的私有变量)
    @FindBy(id = "user-name")
    private WebElement usernameInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "h3[data-test='error']")
    private WebElement errorMessage;


    // 3. 业务动作 (对外暴露的方法)
    public void login(String user, String pwd) {
        usernameInput.sendKeys(user);
        passwordInput.sendKeys(pwd);
        loginButton.click();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }
}