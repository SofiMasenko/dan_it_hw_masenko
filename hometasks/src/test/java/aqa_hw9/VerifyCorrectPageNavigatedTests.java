package aqa_hw9;

import org.testng.Assert;
import org.testng.annotations.Test;

public class VerifyCorrectPageNavigatedTests extends BaseTest {


    @Test
    public void verifyUserCanBeNavigatedToTheCorrectCategoryPage (){

        int firstCategory = 1;

        HomePage homePage = new HomePage();
        homePage.clickOnMainMenuButton();

        CatalogMainMenuPage catalogMainMenuPage = new CatalogMainMenuPage();
        String expectedCategoryName = catalogMainMenuPage.getCategoryName(firstCategory);

        catalogMainMenuPage.clickOnCategory(firstCategory);

        CategoryDetailsPage categoryDetailsPage = new CategoryDetailsPage();
        String actualCategoryName = categoryDetailsPage.getCategoryPageTitle();

        Assert.assertTrue(actualCategoryName.contains(expectedCategoryName));
    }

    @Test
    public void verifyUserCanBeNavigatedToTheCorrectSubcategoryPage (){

        int secondCategory = 2;
        int secondSubcategoryIndex = 2;

        HomePage homePage = new HomePage();
        homePage.clickOnMainMenuButton();

        CatalogMainMenuPage catalogMainMenuPage = new CatalogMainMenuPage();
        catalogMainMenuPage.clickOnCategory(secondCategory);

        CategoryDetailsPage categoryDetailsPage = new CategoryDetailsPage();
        String expectedSubcategoryName = categoryDetailsPage.getSubcategoryLinkButtonName(secondSubcategoryIndex);

        categoryDetailsPage.clickOnSubcategory(secondSubcategoryIndex);

        SubcategoryDetailsPage subcategoryDetailsPage = new SubcategoryDetailsPage();
        String actualSubcategoryName = subcategoryDetailsPage.getSubcategoryPageTitleName();

        Assert.assertTrue(actualSubcategoryName.contains(expectedSubcategoryName));
    }
}
