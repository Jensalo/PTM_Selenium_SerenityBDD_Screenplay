package com.utest.starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.utest.starter.ui.UTestRegistrationPage;

public class FillRegistrationStep3 implements Task {

  private final String computadoraOS;
  private final String computadoraVersion;
  private final String computadoraIdioma;
  private final String dispositivoMovil;
  private final String modelo;
  private final String osMovil;

  public FillRegistrationStep3(String computadoraOS, String computadoraVersion, String computadoraIdioma,
      String dispositivoMovil, String modelo, String osMovil) {
    this.computadoraOS = computadoraOS;
    this.computadoraVersion = computadoraVersion;
    this.computadoraIdioma = computadoraIdioma;
    this.dispositivoMovil = dispositivoMovil;
    this.modelo = modelo;
    this.osMovil = osMovil;
  }

  public static FillRegistrationStep3 withDeviceData(String computadoraOS, String computadoraVersion,
      String computadoraIdioma,
      String dispositivoMovil, String modelo, String osMovil) {
    return new FillRegistrationStep3(computadoraOS, computadoraVersion, computadoraIdioma, dispositivoMovil, modelo,
        osMovil);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {

    // Esperar a que aparezca el formulario del Step 3 y confirmar que estamos en el
    // lugar correcto
    try {
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.STEP3_TITLE, isVisible()).forNoMoreThan(15).seconds());
    } catch (Exception e) {
      System.out.println("Título de Step 3 no encontrado, intentando con contenedor...");
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.STEP3_CONTAINER, isVisible()).forNoMoreThan(10).seconds());
    }

    // Esperar a que los dropdowns estén disponibles
    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.COMPUTER_OS_DROPDOWN, isVisible()).forNoMoreThan(10).seconds());

    // Llenar información de computadora
    if (computadoraOS != null && !computadoraOS.isEmpty()) {
      actor.attemptsTo(
          Click.on(UTestRegistrationPage.COMPUTER_OS_DROPDOWN),
          SelectFromOptions.byVisibleText(computadoraOS).from(UTestRegistrationPage.COMPUTER_OS_DROPDOWN));
    }

    if (computadoraVersion != null && !computadoraVersion.isEmpty()) {
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.COMPUTER_VERSION_DROPDOWN, isVisible()).forNoMoreThan(5).seconds(),
          Click.on(UTestRegistrationPage.COMPUTER_VERSION_DROPDOWN),
          SelectFromOptions.byVisibleText(computadoraVersion).from(UTestRegistrationPage.COMPUTER_VERSION_DROPDOWN));
    }

    if (computadoraIdioma != null && !computadoraIdioma.isEmpty()) {

      actor.attemptsTo(
          Click.on(UTestRegistrationPage.COMPUTER_LANGUAGE_DROPDOWN),
          SelectFromOptions.byVisibleText(computadoraIdioma).from(UTestRegistrationPage.COMPUTER_LANGUAGE_DROPDOWN));
    }

    // Llenar información de dispositivo móvil
    if (dispositivoMovil != null && !dispositivoMovil.isEmpty()) {

      actor.attemptsTo(
          Click.on(UTestRegistrationPage.MOBILE_BRAND_DROPDOWN),
          SelectFromOptions.byVisibleText(dispositivoMovil).from(UTestRegistrationPage.MOBILE_BRAND_DROPDOWN));
    }

    if (modelo != null && !modelo.isEmpty()) {

      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.MOBILE_MODEL_DROPDOWN, isVisible()).forNoMoreThan(5).seconds(),
          Click.on(UTestRegistrationPage.MOBILE_MODEL_DROPDOWN),
          SelectFromOptions.byVisibleText(modelo).from(UTestRegistrationPage.MOBILE_MODEL_DROPDOWN));
    }

    if (osMovil != null && !osMovil.isEmpty()) {

      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.MOBILE_OS_DROPDOWN, isVisible()).forNoMoreThan(5).seconds(),
          Click.on(UTestRegistrationPage.MOBILE_OS_DROPDOWN),
          SelectFromOptions.byVisibleText(osMovil).from(UTestRegistrationPage.MOBILE_OS_DROPDOWN));
    }

    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.NEXT_LAST_STEP_BUTTON, isVisible()).forNoMoreThan(5).seconds(),
        Click.on(UTestRegistrationPage.NEXT_LAST_STEP_BUTTON));

    // Espera adicional después del clic para permitir la transición
    try {
      Thread.sleep(1000); // 1 segundo para asegurar transición
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }

  }

}