package aqa_hw7;

import org.testng.annotations.DataProvider;

public class TestProvider {

    @DataProvider (name = "invalidLoginData")

    public Object[] [] getInvalidData (){
        return new Object[][] {
                {"", ""},
                {"some_name@gmail.com","123"},
                {"@gmail.com","002586143"},
                {"another.name@gmail.com",""},
                {"","102356644ss"}
        };
    }
}
