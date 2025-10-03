package com.utest.starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.utest.starter.ui.UTestRegistrationPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FillRegistrationStep1 implements Task {

  private final String firstName;
  private final String lastName;
  private final String email;
  private final String birthMonth;
  private final String birthDay;
  private final String birthYear;

  public FillRegistrationStep1(String firstName, String lastName, String email,
      String birthMonth, String birthDay, String birthYear) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.email = email;
    this.birthMonth = birthMonth;
    this.birthDay = birthDay;
    this.birthYear = birthYear;
  }

  public static FillRegistrationStep1 withPersonalData(String firstName, String lastName,
      String email, String birthMonth,
      String birthDay, String birthYear) {
    return new FillRegistrationStep1(firstName, lastName, email, birthMonth, birthDay, birthYear);
  }

  @Override
  public <T extends Actor> void performAs(T actor) {
    // Generar email único si se especifica UNIQUE_EMAIL
    String actualEmail = email;
    if ("UNIQUE_EMAIL".equals(email)) {
      String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
      actualEmail = "juan.perez.test." + timestamp + "@email.com";
    }

    actor.attemptsTo(
        // Esperar que el formulario esté visible
        WaitUntil.the(UTestRegistrationPage.FIRST_NAME_FIELD, isVisible()).forNoMoreThan(10).seconds(),

        // Llenar el nombre
        Enter.theValue(firstName).into(UTestRegistrationPage.FIRST_NAME_FIELD),

        // Llenar el apellido
        Enter.theValue(lastName).into(UTestRegistrationPage.LAST_NAME_FIELD),

        // Llenar el email (único si corresponde)
        Enter.theValue(actualEmail).into(UTestRegistrationPage.EMAIL_FIELD),

        // Seleccionar el mes de nacimiento
        Click.on(UTestRegistrationPage.BIRTH_MONTH_DROPDOWN),
        SelectFromOptions.byVisibleText(birthMonth).from(UTestRegistrationPage.BIRTH_MONTH_DROPDOWN),

        // Seleccionar el día de nacimiento
        Click.on(UTestRegistrationPage.BIRTH_DAY_DROPDOWN),
        SelectFromOptions.byVisibleText(birthDay).from(UTestRegistrationPage.BIRTH_DAY_DROPDOWN),

        // Seleccionar el año de nacimiento
        Click.on(UTestRegistrationPage.BIRTH_YEAR_DROPDOWN),
        SelectFromOptions.byVisibleText(birthYear).from(UTestRegistrationPage.BIRTH_YEAR_DROPDOWN),

        // Hacer clic en el botón "Next: Location"
        WaitUntil.the(UTestRegistrationPage.NEXT_LOCATION_BUTTON, isClickable()).forNoMoreThan(5).seconds(),
        Click.on(UTestRegistrationPage.NEXT_LOCATION_BUTTON));
  }
}