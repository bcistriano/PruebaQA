package com.castor.spotify.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {
    public static final Target EMAIL = Target.the("campo email")
            .located(By.id("login-username"));
    public static final Target PASSWORD = Target.the("campo password")
            .located(By.id("login-password"));
    public static final Target LOGIN_BUTTON = Target.the("boton login")
            .located(By.id("login-button"));
    public static final Target ERROR_MESSAGE = Target.the("mensaje de error")
            .located(By.cssSelector(".alert, .message, .Error, .login__form .error"));
}
