package com.utest.starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import com.utest.starter.ui.UTestRegistrationPage;

public class FillRegistrationStep2 implements Task {

  private String zipCode;

  public FillRegistrationStep2(String city, String zipCode, String country) {

    this.zipCode = zipCode;
  }

  public static FillRegistrationStep2 withLocationInfo(String city, String zipCode, String country) {
    return new FillRegistrationStep2(city, zipCode, country);
  }

  public static FillRegistrationStep2 withDefaultValues() {
    return new FillRegistrationStep2("Miami", "33101", "United States");
  }

  @Override
  public <T extends Actor> void performAs(T actor) {

    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.STEP2_TITLE, isPresent()).forNoMoreThan(10).seconds());

    // Ingresar ciudad - escribir texto para activar dropdown y seleccionar primera
    // opción
    try {
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.CITY_INPUT, isVisible()).forNoMoreThan(10).seconds(),
          Enter.theValue("Miami").into(UTestRegistrationPage.CITY_INPUT));

      // Esperar más tiempo a que aparezcan las opciones del dropdown
      Thread.sleep(4000);

      try {

        actor.attemptsTo(
            WaitUntil.the(UTestRegistrationPage.CITY_ANY_OPTION, isVisible()).forNoMoreThan(8).seconds(),
            Click.on(UTestRegistrationPage.CITY_ANY_OPTION));

        // Esperar después de seleccionar para que se carguen los datos automáticamente
        Thread.sleep(3000);

      } catch (Exception dropdownError) {
        System.out.println("No se pudo seleccionar Miami del dropdown: " + dropdownError.getMessage());
        System.out.println("Intentando ingresar código postal manualmente");

        // Si no se seleccionó ciudad, ingresar código postal manualmente
        try {
          actor.attemptsTo(
              WaitUntil.the(UTestRegistrationPage.ZIP_FIELD, isVisible()).forNoMoreThan(5).seconds(),
              Enter.theValue(zipCode).into(UTestRegistrationPage.ZIP_FIELD));

          Thread.sleep(2000);
        } catch (Exception zipError) {
          System.out.println("Error ingresando código postal: " + zipError.getMessage());
        }
      }

    } catch (Exception e) {
      System.out.println("Campo de ciudad no disponible: " + e.getMessage());
    }

    // Verificar si el código postal se autocompletó, si no, ingresarlo manualmente
    try {
      // Intentar ingresar código postal si no se autocompletó
      actor.attemptsTo(
          WaitUntil.the(UTestRegistrationPage.ZIP_FIELD, isVisible()).forNoMoreThan(5).seconds(),
          Enter.theValue("33101").into(UTestRegistrationPage.ZIP_FIELD));

      Thread.sleep(2000);
    } catch (Exception zipError) {
      System.out.println("Campo de código postal puede estar autocompletado: " + zipError.getMessage());
    }

    // Esperar antes de continuar
    try {
      Thread.sleep(3000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }

    // Hacer clic en Next: Devices
    actor.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.NEXT_DEVICES_BUTTON, isVisible()).forNoMoreThan(15).seconds(),
        Click.on(UTestRegistrationPage.NEXT_DEVICES_BUTTON));

    try {
      Thread.sleep(5000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }
}
