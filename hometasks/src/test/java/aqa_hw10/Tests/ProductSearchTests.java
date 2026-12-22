package aqa_hw10.Tests;


import aqa_hw10.Pages.HomePage;
import aqa_hw10.Pages.ProductDetailPage;
import aqa_hw10.Pages.SearchResultPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSearchTests extends BaseTest {

    @Test
    @Description("This test verifies the search for products using the keyword 'Royal Canin'" +
            "and checks for the presence of the search query in the names of the first two products found.")
    @Epic("Searching")
    @Feature("Product search")
    @Story("Search for a product by brand name")
    @Link(name = "SomeNewRules", url = "https://some.new.link")
    @Issue("Jira 999 ")
    public void VerifySearchingWorksCorrectly (){
        String textToSearch = "Royal Canin";
        int firstProductIndex = 1;
        int secondProductIndex = 2;

        HomePage homePage = new HomePage();
        homePage.enterTextToSearchField(textToSearch);
        homePage.clickOnSearchButton();

        SearchResultPage searchResultPage = new SearchResultPage();
        String firstProductName = searchResultPage.getProductName(firstProductIndex);
        String secondProductName = searchResultPage.getProductName(secondProductIndex);

        Assert.assertTrue(firstProductName.contains(textToSearch));
        Assert.assertTrue(secondProductName.contains(textToSearch));
    }

    @Test
    @Description("This test verifies the transition to the product details page from search results for the query 'Pro Plan' " +
            "and checks that the product title matches its name in the search list.")
    @Epic("Searching")
    @Feature("Product search")
    @Story("Search for a product by brand name")
    @Link(name = "SomeNewRules", url = "https://some.new.link")
    @Issue("Jira 800 ")
    public void verifyOpenedProductTitleMatchesSearchResult() {
        String textToSearch = "Pro Plan";
        int firstProductIndex = 1;

        HomePage homePage = new HomePage();
        homePage.enterTextToSearchField(textToSearch);
        homePage.clickOnSearchButton();

        SearchResultPage searchResultPage = new SearchResultPage();
        String firstProductName = searchResultPage.getProductName(firstProductIndex);
        searchResultPage.clickOnProductLinkButton(firstProductIndex);

        ProductDetailPage productDetailPage = new ProductDetailPage();
        String actualProductTitle = productDetailPage.getProductPageTitle();

        Assert.assertTrue(actualProductTitle.contains(firstProductName));
    }
}
