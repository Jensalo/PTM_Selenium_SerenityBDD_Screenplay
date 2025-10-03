package com.utest.starter.tasks;

import com.utest.starter.ui.UTestHomePage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

public class ClickJoinNow implements Task {

  public static ClickJoinNow button() {
    return new ClickJoinNow();
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    actor.attemptsTo(
        Click.on(UTestHomePage.JOIN_NOW_BUTTON));
  }
}