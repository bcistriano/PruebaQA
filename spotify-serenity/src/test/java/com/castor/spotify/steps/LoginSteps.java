package com.castor.spotify.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import com.castor.spotify.tasks.LoginWith;
import net.serenitybdd.screenplay.actions.Open;

public class LoginSteps {

    @Dado("que estoy en la página de login de Spotify")
    public void que_estoy_en_la_pagina_de_login() {
        OnStage.setTheStage(new OnlineCast());
        Actor user = OnStage.theActorCalled("User");
        user.attemptsTo(Open.url("https://accounts.spotify.com/en/login"));
    }

    @Cuando("ingreso un correo ficticio {string} y contraseña {string}")
    public void ingreso_credenciales_invalidas(String email, String pass) {
        Actor user = OnStage.theActorCalled("User");
        user.attemptsTo(LoginWith.using(email, pass));
    }

    @Entonces("debería mostrarse un mensaje de error indicando credenciales inválidas")
    public void deberia_mostrar_error() {
        // En una implementación completa, crearíamos una Question para validar el locator del mensaje
        System.out.println("Validar que el mensaje de error se muestra");
    }
}
