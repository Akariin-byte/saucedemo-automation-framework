package stepdefs;


import io.cucumber.java.en.*;
import pages.InventoryPage;

public class PurchaseSteps {
    InventoryPage inventoryPage;
    @Then("I click the product sort container and select {string}")
    public void i_click_the_product_sort_container_and_select(String sortOption) {
        // 1. 初始化页面对象（沿用之前的逻辑，声明在类级别，这里赋值）
        inventoryPage = new InventoryPage();

        // 2. 调用我们之前讨论过的 Select 业务方法
        inventoryPage.selectSortByText(sortOption);

        // 打印一下日志，方便你调试
        System.out.println("选择了排序方式: " + sortOption);
    }

}
