package com.utest.starter.hooks;

import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class WebDriverSetupHooks {

  @Before
  public void setupWebDriver() {
    // Configurar WebDriverManager para Chrome
    WebDriverManager.chromedriver().setup();
  }
}