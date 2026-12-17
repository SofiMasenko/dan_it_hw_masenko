package aqa_hw9;


import static com.codeborne.selenide.Selenide.$;

public class HomePage {


    public void enterSearchText (String textToSearch){
        $("[type='text']").setValue(textToSearch);
    }

    public void clickOnSearchButton (){
        $("[class='search__btn flex middle-xs center-xs']").click();
    }

    public void clickOnMainMenuButton (){
        $("div.button-menu-main").click();
    }

    public void clickOnUserInfoButton (){
       $("div.user-info").click();
    }



}
