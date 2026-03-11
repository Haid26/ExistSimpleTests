package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.MainPage;
import utils.RandomUtils;

import static com.codeborne.selenide.Selenide.sleep;

public class MainPageTests extends TestBase{
    MainPage mainPage = new MainPage();
String query;
    @Test
    @DisplayName("Search test")
    public void SearchTest(){
        query = "green";
        mainPage.openPage()
                .hideBanner()
                .searchQuery(query)
                .checkSearchQuery(query);
    }

    @Test
    @DisplayName("Add to cart test")
    public void addToCartTest(){
        query = RandomUtils.getRandomPart();
        mainPage.openPage()
                .hideBanner()
                .searchQuery(query)
                .addToCart()
                .checkAddingToCart(query);
    }
}
