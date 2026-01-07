package com.saucedemo.pages;

import com.base.BasePage;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By errorMessage = By.cssSelector("#login_button_container h3");

    public LoginPage setUsername(String username) {
        set(usernameField, username);
        return this;
    }

    public LoginPage setPassword(String password) {
        set(passwordField, password);
        return this;
    }

    public ProductsPage clicklLoginButton() {
        click(loginButton);
        return new ProductsPage();
    }

    public ProductsPage logInToApplication(String username, String password) {
      setUsername(username);
      setPassword(password);
      return clicklLoginButton();
    }

    public String getErrorMessage() {
        return find(errorMessage).getText();
    }
}
