package com.utest.starter.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class UTestHomePage {

  public static final Target JOIN_NOW_BUTTON = Target.the("botón Join Now")
      .locatedBy("//a[contains(@href, '/signup') or contains(text(), 'Join Now') or contains(text(), 'Sign Up')]");

  public static final Target HEADER_LOGO = Target.the("logo de uTest en el header")
      .located(By.cssSelector("header img, .header img, .logo img"));

  public static final Target MAIN_HEADING = Target.the("título principal de la página")
      .located(By.cssSelector("h1, .hero h1, .main-heading"));

  public static final Target NAVIGATION_MENU = Target.the("menú de navegación")
      .located(By.cssSelector("nav, .navigation, .main-nav"));

}