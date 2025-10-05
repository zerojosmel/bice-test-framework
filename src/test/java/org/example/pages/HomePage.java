package org.example.pages;

import org.example.TestContext;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private final By signInLink = By.cssSelector("[data-test='nav-sign-in']");

    private final By rut = By.id("username");

    public HomePage(TestContext context) {
        super(context.driver);
    }

    public void navigateToSignIn() {
        driver.findElement(signInLink).click();
    }

    public void RutSignIn() {
        driver.findElement(rut);
    }
}
