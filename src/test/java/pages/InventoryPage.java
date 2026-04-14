package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage extends BasePages {
    private WebDriver driver;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;

    @FindBy(className = "product_sort_container")
    private List<WebElement> itemPrices;


    public String getTitle() {
        return pageTitle.getText();
    }

    public boolean isInventoryDisplayed() {
        return pageTitle.isDisplayed();
    }

    // 业务方法：根据文本选择排序方式（例如 "Perice (low to high)"）
    public void  selectSortByText(String sortText) {
        Select selectSortBy = new Select(sortDropdown);
        selectSortBy.selectByVisibleText(sortText);
    }

    public List<Double> getAllItemPrices(){
        List<Double> listItemPrices = new ArrayList<>();
        for (int i = 0; i<itemPrices.size(); i++){
            String itemPrice = itemPrices.get(i).getText().replace("$","");
            listItemPrices.add(Double.valueOf(itemPrice));
        }
        return listItemPrices;
    }




}