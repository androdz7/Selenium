package part3_4.com.base.demoqa.tests.part4.interactions;

import org.testng.Assert;
import org.testng.annotations.Test;
import part3_4.com.base.demoqa.base.BaseTest;

public class KeyboardTest extends BaseTest {

    @Test
    public void testApplicationUsingKeyboard() {
        var textBoxPage = homePage.goToElements().clickTextBox();
        textBoxPage.setFullName("Andro Dzamukashvili");
        textBoxPage.setEmail("andro.dzamukashvili@gmail.com");
        textBoxPage.setCurrentAddress("123 Selenium Avenue");
        textBoxPage.setCurrentAddress("Suite 3100");
        textBoxPage.setCurrentAddress("Atlanta, Georgia");
        textBoxPage.clickSubmitButton();
        String actualAddress =  textBoxPage.getCurrentAddress();
        Assert.assertTrue(actualAddress.contains("Suite 3100"),
                "\n Actual Address Does Not Contain Suite 3100 \n");
    }
}