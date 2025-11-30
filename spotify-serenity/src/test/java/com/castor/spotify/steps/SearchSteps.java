package com.castor.spotify.steps;

import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import com.castor.spotify.tasks.SearchFor;
import com.castor.spotify.questions.SearchResultsContains;
import net.serenitybdd.screenplay.actions.Open;

public class SearchSteps {

    @Dado("que estoy en la página principal de Spotify Web")
    public void que_estoy_en_la_pagina_principal() {
        OnStage.setTheStage(new OnlineCast());
        Actor user = OnStage.theActorCalled("User");
        user.attemptsTo(Open.url("https://open.spotify.com/"));
    }

    @Cuando("busco el término {string}")
    public void busco_el_termino(String term) {
        Actor user = OnStage.theActorCalled("User");
        user.attemptsTo(SearchFor.theTerm(term));
    }

    @Entonces("debería visualizar resultados relacionados con {string}")
    public void deberia_visualizar_resultados(String term) {
        Actor user = OnStage.theActorCalled("User");
        boolean ok = SearchResultsContains.contains(term).answeredBy(user);
        if (!ok) {
            throw new AssertionError("No se encontraron resultados relacionados con: " + term);
        }
    }
}
