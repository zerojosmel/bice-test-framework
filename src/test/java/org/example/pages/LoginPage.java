package org.example.pages;

import org.example.TestContext;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private final By rutUsuario = By.id("username");

    private final By passwordUsuario = By.id("labelPassword");

    private final By emailInput = By.cssSelector("[data-test='email']");

    private final By passwordInput = By.cssSelector("[data-test='password']");

    private final By loginButton = By.cssSelector("[data-test='login-submit']");

    private final By errorMessage = By.cssSelector("[data-test='login-error']");

    public LoginPage(TestContext context) {
        super(context.driver);
    }

    public void login(String rut, String password) {
        driver.findElement(emailInput).sendKeys(rut);
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
        driver.findElement(rutUsuario).sendKeys(rut);
        driver.findElement(passwordUsuario).sendKeys(password);
    }

    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }
}
