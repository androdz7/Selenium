package com.demoqa.pages.elements;

import org.openqa.selenium.By;

import static utilities.GetUtility.getText;
import static utilities.WaitUtility.*;

public class DynamicPropertiesPage extends ElementsPage {

    private By visivbleAfterButton = By.id("visibleAfter");

    public String getVisibleAfterButtonText() {
        explicitWaitUntilVisible(5, visivbleAfterButton);
        String visibleText = getText(visivbleAfterButton);
        System.out.println("Button Text: " + visibleText);
        return visibleText;
    }
}
