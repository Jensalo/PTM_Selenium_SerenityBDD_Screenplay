package com.utest.starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.utest.starter.ui.UTestRegistrationPage;

public class FillRegistrationStep4 implements Task {

  private final String password;
  private final String confirmPassword;

  public FillRegistrationStep4(String password, String confirmPassword) {
    this.password = password;
    this.confirmPassword = confirmPassword;
  }

  public static FillRegistrationStep4 withPasswordData(String password, String confirmPassword) {
    return new FillRegistrationStep4(password, confirmPassword);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {

    // Llenar campo de contraseña
    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.PASSWORD_FIELD, isVisible()).forNoMoreThan(15).seconds(),
        Enter.theValue(password).into(UTestRegistrationPage.PASSWORD_FIELD));

    // Llenar campo de confirmación de contraseña
    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.CONFIRM_PASSWORD_FIELD, isVisible()).forNoMoreThan(15).seconds(),
        Enter.theValue(confirmPassword).into(UTestRegistrationPage.CONFIRM_PASSWORD_FIELD));

    // Marcar checkbox de términos de uso
    try {
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.TERMS_OF_USE_CHECKBOX, isVisible()).forNoMoreThan(15).seconds(),
          JavaScriptClick.on(UTestRegistrationPage.TERMS_OF_USE_CHECKBOX));
    } catch (Exception e) {
      // Fallback: intentar con clic normal
      actor.attemptsTo(Click.on(UTestRegistrationPage.TERMS_OF_USE_CHECKBOX));
    }

    // Marcar checkbox de política de privacidad
    try {
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.PRIVACY_POLICY_CHECKBOX, isVisible()).forNoMoreThan(15).seconds(),
          JavaScriptClick.on(UTestRegistrationPage.PRIVACY_POLICY_CHECKBOX));
    } catch (Exception e) {
      // Fallback: intentar con clic normal
      actor.attemptsTo(Click.on(UTestRegistrationPage.PRIVACY_POLICY_CHECKBOX));
    }

    // Hacer clic en el botón Complete Setup
    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.COMPLETE_SETUP_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
        Click.on(UTestRegistrationPage.COMPLETE_SETUP_BUTTON));

    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }

    // Validar que aparece el mensaje de confirmación de email
    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.EMAIL_CONFIRMATION_MESSAGE, isVisible()).forNoMoreThan(20).seconds());

  }
}