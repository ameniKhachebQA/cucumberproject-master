package com.runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class) // Utilisation correcte de JUnit avec Cucumber
@CucumberOptions(
    features = "src/test/resources/Features", // Chemin vers vos fichiers .feature
    glue = "com.stepDefinitions",             // Chemin vers vos classes Step Definitions
    tags = "@regression",                     // Tags pour filtrer les scénarios
    plugin = {
        "pretty", 
        "html:target/cucumber-reports/cucumber.html", // Rapport HTML
        "json:target/cucumber-reports/cucumber.json"  // Rapport JSON
    },
    monochrome = true                          // Amélioration de la lisibilité dans la console
)

public class TestRunner {
    // Classe vide, utilisée uniquement pour exécuter les tests
}
