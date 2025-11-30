package com.castor.spotify.runners;

import net.serenitybdd.cucumber.CucumberWithSerenity;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features", glue = { "com.castor.spotify.steps" },
        // *** CORRECCIÓN: Agregar plugins explícitamente para ayudar a la inicialización de Serenity ***
        plugin = { "pretty", "html:target/cucumber-html-report.html", "json:target/cucumber.json",
                "junit:target/cucumber.xml" })
public class CucumberTestSuite {
}
