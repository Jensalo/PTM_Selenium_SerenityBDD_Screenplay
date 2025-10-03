package com.utest.starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.utest.starter.ui.UTestRegistrationPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AcceptTermsAndConditions implements Task {

  public static AcceptTermsAndConditions checkbox() {
    return instrumented(AcceptTermsAndConditions.class);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    try {
      // Esperar a que aparezca el campo de contraseña
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.PASSWORD_FIELD, isVisible()).forNoMoreThan(10).seconds());

      // Llenar el campo de contraseña
      actor.attemptsTo(
          Enter.theValue("TestPassword123!").into(UTestRegistrationPage.PASSWORD_FIELD));

      // Llenar el campo de confirmación de contraseña
      actor.attemptsTo(
          Enter.theValue("TestPassword123!").into(UTestRegistrationPage.CONFIRM_PASSWORD_FIELD));

      // Aceptar términos de uso
      actor.attemptsTo(
          Click.on(UTestRegistrationPage.TERMS_OF_USE_CHECKBOX));

      // Aceptar política de privacidad
      actor.attemptsTo(
          Click.on(UTestRegistrationPage.PRIVACY_POLICY_CHECKBOX));

      // Hacer clic en "Complete Setup" para finalizar el registro
      actor.attemptsTo(
          Click.on(UTestRegistrationPage.COMPLETE_SETUP_BUTTON));

    } catch (Exception e) {
      // Si no estamos en el paso final, intentar hacer clic en el botón Next como
      // fallback
      actor.attemptsTo(
          Click.on(UTestRegistrationPage.NEXT_LOCATION_BUTTON));
    }
  }
}