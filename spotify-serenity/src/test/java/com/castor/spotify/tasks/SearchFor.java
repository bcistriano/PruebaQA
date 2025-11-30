package com.castor.spotify.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Hit;
import com.castor.spotify.pages.HomePage;
import org.openqa.selenium.Keys;

public class SearchFor implements Task {
    private final String term;
    public SearchFor(String term) { this.term = term; }

    public static SearchFor theTerm(String term) { return new SearchFor(term); }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(term).into(HomePage.SEARCH_INPUT),
                Hit.the(Keys.ENTER).into(HomePage.SEARCH_INPUT)
        );
    }
}
