package com.utest.starter.tasks;

import com.utest.starter.ui.UTestRegistrationPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.questions.Visibility;

public class CloseBanner implements Task {

  public static CloseBanner ifPresent() {
    return new CloseBanner();
  }

  @Override
  public <T extends Actor> void performAs(T actor) {

    try {
      // Intentar cerrar banner de cookies si está presente
      if (actor.asksFor(Visibility.of(UTestRegistrationPage.COOKIE_BANNER))) {

        try {
          actor.attemptsTo(Click.on(UTestRegistrationPage.BANNER_CLOSE_BUTTON));

        } catch (Exception e) {
          System.out.println("No se pudo cerrar el banner de cookies - continuando");
        }
      }
    } catch (Exception e) {
      System.out.println("No se encontró banner de cookies");
    }

    try {
      // Intentar cerrar banner promocional si está presente
      if (actor.asksFor(Visibility.of(UTestRegistrationPage.PROMOTIONAL_BANNER))) {

        try {
          actor.attemptsTo(Click.on(UTestRegistrationPage.BANNER_CLOSE_BUTTON));

        } catch (Exception e) {
          System.out.println("No se pudo cerrar el banner promocional - continuando");
        }
      }
    } catch (Exception e) {
      System.out.println("No se encontró banner promocional");
    }

    try {
      // Intentar cerrar cualquier botón de cierre visible sin esperar
      if (actor.asksFor(Visibility.of(UTestRegistrationPage.BANNER_CLOSE_BUTTON))) {

        actor.attemptsTo(Click.on(UTestRegistrationPage.BANNER_CLOSE_BUTTON));

      }
    } catch (Exception e) {
      System.out.println("No se encontraron banners para cerrar o no se pudieron cerrar");
    }

  }
}