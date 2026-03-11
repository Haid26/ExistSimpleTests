package pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.conditions.Visible;
import com.mifmif.common.regex.Main;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.innerText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class MainPage {
    private final SelenideElement cityBanner = $(".shop-data__confirm-office"),
    cityBannerCloseButton = $("[onclick=OfficeConfirmer.CloseConfirmMessage()]"),
    searchInput = $("#pcode"),
    searchSubmitButton = $(".header-search__search-submit-btn"),
    searchResults = $("#form1"),
    addToCartButton = $(".basket");

    private CartPage cartPage = new CartPage();
    @Step("open main page")
    public MainPage openPage(){
        open("/");
        return this;
    }

    @Step("Hide city chois banner")
    public MainPage hideBanner(){
        if(cityBanner.is(visible))
            cityBannerCloseButton.click();
        return this;
    }

    @Step ("Search \"{query}\"")
    public MainPage searchQuery(String query){
        searchInput.setValue(query);
        searchSubmitButton.click();
        return this;
    }

    @Step("Check that \"{query}\" was searched")
    public MainPage checkSearchQuery(String query){
        searchResults.shouldHave(innerText(query));
        return this;
    }

    @Step("Select add to cart parts")
    public MainPage addToCart(){
        addToCartButton.click();
        return this;
    }

    @Step("Check part in basket")
    public MainPage checkAddingToCart(String value){
        cartPage.openPage();
        cartPage.checkPartNumber(value);
        return this;
    }
}
