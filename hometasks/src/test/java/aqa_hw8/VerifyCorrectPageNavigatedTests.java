package aqa_hw8;

import org.testng.Assert;
import org.testng.annotations.Test;

public class VerifyCorrectPageNavigatedTests extends BaseTest {


    @Test
    public void verifyUserCanBeNavigatedToTheCorrectCategoryPage (){

        int firstCategory = 1;

        HomePage homePage = new HomePage(getDriver());
        homePage.clickOnMainMenuButton();

        CatalogMainMenuPage catalogMainMenuPage = new CatalogMainMenuPage(getDriver());
        String expectedCategoryName = catalogMainMenuPage.getCategoryName(firstCategory);

        catalogMainMenuPage.clickOnCategory(firstCategory);

        CategoryDetailsPage categoryDetailsPage = new CategoryDetailsPage(getDriver());
        String actualCategoryName = categoryDetailsPage.getCategoryPageTitle();

        Assert.assertTrue(actualCategoryName.contains(expectedCategoryName));
    }

    @Test
    public void verifyUserCanBeNavigatedToTheCorrectSubcategoryPage (){

        int secondCategory = 2;
        int secondSubcategoryIndex = 2;

        HomePage homePage = new HomePage(getDriver());
        homePage.clickOnMainMenuButton();

        CatalogMainMenuPage catalogMainMenuPage = new CatalogMainMenuPage(getDriver());
        catalogMainMenuPage.clickOnCategory(secondCategory);

        CategoryDetailsPage categoryDetailsPage = new CategoryDetailsPage(getDriver());
        String expectedSubcategoryName = categoryDetailsPage.getSubcategoryLinkButtonName(secondSubcategoryIndex);

        categoryDetailsPage.clickOnSubcategory(secondSubcategoryIndex);

        SubcategoryDetailsPage subcategoryDetailsPage = new SubcategoryDetailsPage(getDriver());
        String actualSubcategoryName = subcategoryDetailsPage.getSubcategoryPageTitleName();

        Assert.assertTrue(actualSubcategoryName.contains(expectedSubcategoryName));
    }
}
