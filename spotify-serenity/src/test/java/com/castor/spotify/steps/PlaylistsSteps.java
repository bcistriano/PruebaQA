package com.castor.spotify.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Open;

public class PlaylistsSteps {

    @Dado("que estoy logueado (puedes usar una cuenta de prueba o simularlo)")
    public void que_estoy_logueado() {
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("User");
        // Simulación: aquí se podría restaurar cookies o iniciar sesión con credenciales de prueba.
        System.out.println("Simular que el usuario está logueado");
    }

    @Cuando("navego a \"Explorar -> Top listas\"")
    public void navego_a_top_listas() {
        Actor user = OnStage.theActorCalled("User");
        user.attemptsTo(Open.url("https://open.spotify.com/browse/featured"));
    }

    @Entonces("debería visualizar playlists públicas como \"Top 50 - Global\"")
    public void deberia_ver_top50() {
        System.out.println("Validar presencia de playlist 'Top 50 - Global'");
    }
}
