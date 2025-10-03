package com.utest.starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class NavigateToUTest implements Task {

  private final String url;

  public NavigateToUTest(String url) {
    this.url = url;
  }

  public static NavigateToUTest homePage() {
    return new NavigateToUTest("https://utest.com");
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    actor.attemptsTo(
        Open.url(url));

    // Maximizar la ventana del navegador
    BrowseTheWeb.as(actor).getDriver().manage().window().maximize();
  }
}