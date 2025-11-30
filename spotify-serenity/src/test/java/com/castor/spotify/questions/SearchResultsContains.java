package com.castor.spotify.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import com.castor.spotify.pages.HomePage;
import org.openqa.selenium.WebElement;

public class SearchResultsContains implements Question<Boolean> {

    private final String expected;

    public SearchResultsContains(String expected) {
        this.expected = expected;
    }

    public static SearchResultsContains contains(String expected) {
        return new SearchResultsContains(expected);
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        try {
            WebElement element = HomePage.SEARCH_RESULTS.resolveFor(actor).getWrappedElement();
            return element.getText().toLowerCase().contains(expected.toLowerCase());
        } catch (Exception e) {
            return false;
        }
    }
}

