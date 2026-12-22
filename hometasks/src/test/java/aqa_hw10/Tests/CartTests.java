package aqa_hw10.Tests;

import aqa_hw10.Pages.*;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {

    @Test
    @Description("This test verifying the search for a product by name, " +
            "adding it to the cart from the product page, " +
            "and ensuring the selected item is displayed correctly in the cart.")
    @Epic("Search and Cart")
    @Feature("Adding an item to the cart")
    @Story("Adding product to the cart from product page")
    @Link(name = "Requirement", url = "https://some.link")
    @Issue("Trello 157")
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
        productDetailPage.clickOnViewCartPageButton();

        ViewCartPage viewCurtPage = new ViewCartPage();
        viewCurtPage.clickOnGoToCartPageButton();

        CartPage curtPage = new CartPage();
        String productNameInCart = curtPage.getProductNameInCart();

        Assert.assertTrue(productNameInCart.contains(productNameOnProductDetailPage));

    }

    @Test
    @Description("This test verifying that the confirmation popup window in cart is displayed.")
    @Epic("Confirm window in cart")
    @Feature("Cleaning cart")
    @Story("Cleaning cart and verify that confirm window is displayed")
    @Link(name = "SomeRules", url = "https://some.link")
    @Issue("Trello 333")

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
        productDetailPage.clickOnViewCartPageButton();

        ViewCartPage viewCurtPage = new ViewCartPage();
        viewCurtPage.clickOnGoToCartPageButton();

        CartPage cartPage = new CartPage();
        cartPage.clickOnCleanCartButton();

        Assert.assertTrue(cartPage.isConfirmPopupDisplayed());
    }
}
