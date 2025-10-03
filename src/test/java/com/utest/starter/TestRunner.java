package com.utest.starter;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features", glue = "com.utest.starter.stepdefinitions", plugin = {
    "pretty", "html:target/cucumber-reports" }, tags = "@flujo-completo")
public class TestRunner {
}