package pages;

import com.robin.test.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePages {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePages() {
        this.driver = DriverManager.getDriver();
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
        // 3. 关键：统一执行 PageFactory 初始化，子类就不用再写了
        PageFactory.initElements(driver, this);
    }
}
