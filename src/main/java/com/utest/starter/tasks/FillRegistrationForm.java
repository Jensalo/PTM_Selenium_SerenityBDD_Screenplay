package com.utest.starter.tasks;

import com.utest.starter.ui.UTestRegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class FillRegistrationForm implements Task {

  private final Map<String, String> userData;

  public FillRegistrationForm(Map<String, String> userData) {
    this.userData = userData;
  }

  public static FillRegistrationForm withData(Map<String, String> userData) {
    return instrumented(FillRegistrationForm.class, userData);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Diligenciar campos básicos del formulario
    if (userData.containsKey("firstName")) {
      actor.attemptsTo(
          Enter.theValue(userData.get("firstName")).into(UTestRegistrationPage.FIRST_NAME_FIELD));
    }

    if (userData.containsKey("lastName")) {
      actor.attemptsTo(
          Enter.theValue(userData.get("lastName")).into(UTestRegistrationPage.LAST_NAME_FIELD));
    }

    if (userData.containsKey("email")) {
      actor.attemptsTo(
          Enter.theValue(userData.get("email")).into(UTestRegistrationPage.EMAIL_FIELD));
    }

    // Campos de fecha de nacimiento usando selectores directos
    if (userData.containsKey("birthMonth")) {
      actor.attemptsTo(
          SelectFromOptions.byValue(userData.get("birthMonth")).from(UTestRegistrationPage.BIRTH_MONTH_DROPDOWN));
    }

    if (userData.containsKey("birthDay")) {
      actor.attemptsTo(
          SelectFromOptions.byValue(userData.get("birthDay")).from(UTestRegistrationPage.BIRTH_DAY_DROPDOWN));
    }

    if (userData.containsKey("birthYear")) {
      actor.attemptsTo(
          SelectFromOptions.byValue(userData.get("birthYear")).from(UTestRegistrationPage.BIRTH_YEAR_DROPDOWN));
    }
  }
}