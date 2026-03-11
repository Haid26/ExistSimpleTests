package pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class CartPage {
    private final SelenideElement partId = $(".prc-table__art");

    @Step("Open cart page")
    public CartPage openPage(){
        open("/Profile/Orders/Basket.aspx");
        return this;
    }
    public void checkPartNumber(String value){
        partId.shouldHave(text(value));
    }

}
