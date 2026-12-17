package lecture_examples.SelenideWithOOP;

import lecture_examples.ComparePage;
import lecture_examples.HomePage;
import lecture_examples.SearchResultPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CompareTest extends BaseTest {

    @Test

    public void verifyTwoProductsCanBeCompare (){

        String textToSearch = "iPhone";
        int firstProductIndex = 1;
        int secondProductIndex = 2;

        HomePage homePage = new HomePage();
        homePage.EnterTextInTheSearchField(textToSearch);
        homePage.clickOnSearchButton();

        SearchResultPage searchResultPage = new SearchResultPage();

        String firstProductName = searchResultPage.getProductName(firstProductIndex);
        String secondProductName = searchResultPage.getProductName(secondProductIndex);

        searchResultPage.clickOnProductCompareButton(firstProductIndex);
        searchResultPage.clickOnProductCompareButton(secondProductIndex);
        searchResultPage.clickOnProductCompareButton(secondProductIndex);

        ComparePage comparePage = new ComparePage();

        String firstCompareProductName = comparePage.getCompareProductName(firstProductIndex);
        String secondCompareProductName = comparePage.getCompareProductName(secondProductIndex);

        Assert.assertEquals(firstProductName,firstCompareProductName);
        Assert.assertEquals(secondProductName, secondCompareProductName);









    }

}
