package com.castor.spotify.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage extends PageObject {
    public static final Target SEARCH_INPUT = Target.the("campo de búsqueda")
            .located(By.cssSelector("input[data-testid='search-input'], input[placeholder*='Buscar']"));
    public static final Target SEARCH_RESULTS = Target.the("resultados de búsqueda")
            .located(By.cssSelector("div[role='main']"));
    public static final Target EXPLORE_MENU = Target.the("menu explorar")
            .located(By.cssSelector("a[href*='/browse']"));
}
