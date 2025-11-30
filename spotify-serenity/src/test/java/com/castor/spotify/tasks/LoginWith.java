package com.castor.spotify.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;
import com.castor.spotify.pages.LoginPage;

public class LoginWith implements Task {
    private final String email;
    private final String password;

    public LoginWith(String email, String password){
        this.email = email;
        this.password = password;
    }

    public static LoginWith using(String email, String password){
        return new LoginWith(email, password);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(email).into(LoginPage.EMAIL),
                Enter.theValue(password).into(LoginPage.PASSWORD),
                Click.on(LoginPage.LOGIN_BUTTON)
        );
    }
}
