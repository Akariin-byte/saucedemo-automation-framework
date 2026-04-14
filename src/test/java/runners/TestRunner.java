package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * 这里的 @CucumberOptions 就像是 Spring 的注解配置
 */
@CucumberOptions(
        features = "src/test/resources/features", // 告诉它菜单在哪里
        glue = {"classpath:stepdefs", "hooks"},             // 告诉它厨师（代码）在哪里
        plugin = {                                // 告诉它报告怎么出
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm" // Allure 报告插件
        },
        monochrome = true                         // 终端输出更整洁，不乱码
)
public class TestRunner extends AbstractTestNGCucumberTests {

    // 这一步是“企业级”的关键：开启多线程并行执行
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}