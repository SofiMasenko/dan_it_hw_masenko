package aqa_hw10.Tests;

import aqa_hw10.Pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SomeTests extends BaseTest {

    @Test
    public void verifyProductAddedToCartFromSearch () {

        String wordToSearch = "Ізотік";
        int productIndex = 1;

        HomePage homePage = new HomePage();
        homePage.enterTextToSearchField(wordToSearch);
        homePage.clickOnSearchButton();

        SearchResultPage searchResultPage = new SearchResultPage();
        searchResultPage.clickOnProductLinkButton(productIndex);

        ProductDetailPage productDetailPage = new ProductDetailPage();
        String productNameOnProductDetailPage = productDetailPage.getProductPageTitle();
        productDetailPage.addProductToCart();
        productDetailPage.clickOnViewCurtPageButton();

        ViewCurtPage viewCurtPage = new ViewCurtPage();
        viewCurtPage.clickOnGoToCartPageButton();

        CartPage curtPage = new CartPage();
        String productNameInCart = curtPage.getProductNameInCart();

        Assert.assertTrue(productNameInCart.contains(productNameOnProductDetailPage));

    }

    @Test
    public void verifyClearCartConfirmationPopupDisplayed(){

        String wordToSearch = "Surolan";
        int productIndex = 1;

        HomePage homePage = new HomePage();
        homePage.enterTextToSearchField(wordToSearch);
        homePage.clickOnSearchButton();

        SearchResultPage searchResultPage = new SearchResultPage();
        searchResultPage.clickOnProductLinkButton(productIndex);

        ProductDetailPage productDetailPage = new ProductDetailPage();
        productDetailPage.addProductToCart();
        productDetailPage.clickOnViewCurtPageButton();

        ViewCurtPage viewCurtPage = new ViewCurtPage();
        viewCurtPage.clickOnGoToCartPageButton();

        CartPage cartPage = new CartPage();
        cartPage.clickOnCleanCartButton();

        Assert.assertTrue(cartPage.isConfirmPopupDisplayed());



    }
}
