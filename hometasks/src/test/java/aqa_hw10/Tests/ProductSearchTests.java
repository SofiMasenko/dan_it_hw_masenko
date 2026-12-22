package aqa_hw10.Tests;


import aqa_hw10.Pages.HomePage;
import aqa_hw10.Pages.ProductDetailPage;
import aqa_hw10.Pages.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SearchingTests extends BaseTest {

    @Test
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
