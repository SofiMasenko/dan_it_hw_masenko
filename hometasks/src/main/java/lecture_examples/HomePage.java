package lecture_examples;

import static com.codeborne.selenide.Selenide.$;
import static java.lang.Thread.sleep;

public class HomePage {

    public void EnterTextInTheSearchField (String textToSearch){
        $("[type='text']").setValue(textToSearch);
        waitForSeconds();
    }

    public void clickOnSearchButton (){
        $("[class='search__btn flex middle-xs center-xs']").click();
    }

    private void waitForSeconds (){
        try {
            sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
