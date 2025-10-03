package com.utest.starter.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class UTestRegistrationPage {

  // Banner y elementos de notificación que pueden aparecer
  public static final Target BANNER_CLOSE_BUTTON = Target.the("botón cerrar banner")
      .locatedBy(
          "//button[contains(@class,'close') or contains(@class,'dismiss') or contains(@aria-label,'close') or contains(@aria-label,'dismiss')] | //span[contains(@class,'close')] | //div[contains(@class,'banner')]//button | //div[contains(@class,'notification')]//button | //*[@class='btn-close'] | //*[contains(@class,'modal')]//button[contains(@class,'close')]");

  public static final Target COOKIE_BANNER = Target.the("banner de cookies")
      .locatedBy(
          "//div[contains(@class,'cookie') or contains(text(),'cookie') or contains(text(),'Cookie')] | //div[contains(@id,'cookie')]");

  public static final Target PROMOTIONAL_BANNER = Target.the("banner promocional")
      .locatedBy(
          "//div[contains(@class,'banner') or contains(@class,'promo') or contains(@class,'notification')] | //div[contains(@role,'banner')]");

  // Campos básicos del formulario
  public static final Target FIRST_NAME_FIELD = Target.the("campo de nombre")
      .located(By.id("firstName"));

  public static final Target LAST_NAME_FIELD = Target.the("campo de apellido")
      .located(By.id("lastName"));

  public static final Target EMAIL_FIELD = Target.the("campo de email")
      .located(By.id("email"));

  // Campos de fecha de nacimiento
  public static final Target BIRTH_MONTH_DROPDOWN = Target.the("dropdown de mes de nacimiento")
      .located(By.id("birthMonth"));

  public static final Target BIRTH_DAY_DROPDOWN = Target.the("dropdown de día de nacimiento")
      .located(By.id("birthDay"));

  public static final Target BIRTH_YEAR_DROPDOWN = Target.the("dropdown de año de nacimiento")
      .located(By.id("birthYear"));

  // Botón para continuar al siguiente paso
  public static final Target NEXT_LOCATION_BUTTON = Target.the("botón Next: Location")
      .locatedBy("//button[contains(.,'Next: Location')]");

  // Step 2: Campos de dirección basados en el HTML real
  public static final Target CITY_FIELD = Target.the("campo de ciudad")
      .locatedBy("//input[@name='city' and @type='hidden'] | //ngf-autocomplete[@name='city']");

  public static final Target CITY_INPUT = Target.the("campo de entrada de ciudad")
      .locatedBy("//ngf-autocomplete[@name='city']//input");

  public static final Target CITY_ANY_OPTION = Target.the("primera opción de Miami")
      .locatedBy(
          "//div[contains(text(),'Miami, FL')] | //span[contains(text(),'Miami, FL')] | //*[contains(.,'Miami, FL')]");

  public static final Target ZIP_FIELD = Target.the("campo de código postal")
      .locatedBy("//input[@name='zip' and @id='zip']");

  public static final Target COUNTRY_DROPDOWN = Target.the("dropdown de país")
      .locatedBy("//select[@name='countryId' and @id='countryId']");

  public static final Target STATE_DROPDOWN = Target.the("dropdown de estado")
      .locatedBy("//select[@name='stateId' and @id='stateId']");

  public static final Target NEXT_DEVICES_BUTTON = Target.the("botón Next: Devices")
      .locatedBy(
          "//button[contains(.,'Next: Devices')] | //button[contains(.,'Next')] | //input[@type='submit'] | //button[@type='submit'] | //*[contains(@class,'btn') and contains(.,'Next')] | //*[@ng-click and contains(.,'Next')]");

  // Elemento para verificar que estamos en el Step 2
  public static final Target STEP2_TITLE = Target.the("título de Step 2")
      .locatedBy("//h1[contains(.,'Step 2:') and contains(.,'Add your address')]");

  public static final Target AUTODETECTED_LABEL = Target.the("etiqueta de autodetección")
      .locatedBy("//span[contains(.,'Autodetected')]");

  // Step 3: Campos de dispositivos - selector temporal de depuración
  public static final Target STEP3_TITLE = Target.the("título de Step 3")
      .locatedBy("//form | //div[@class] | //span[@class] | //h1 | //h2 | //h3 | //label");

  // Selector alternativo más flexible para Step 3 - muy genérico para depuración
  public static final Target STEP3_CONTAINER = Target.the("contenedor de Step 3")
      .locatedBy("//body | //form | //div");

  // Campos de computadora basados en ng-model del HTML real
  public static final Target COMPUTER_OS_DROPDOWN = Target.the("dropdown de SO de computadora")
      .locatedBy(
          "//ui-select[@ng-model='registrationData.webDevice.osId']//span[@class='btn btn-default form-control ui-select-toggle']");

  public static final Target COMPUTER_VERSION_DROPDOWN = Target.the("dropdown de versión de computadora")
      .locatedBy(
          "//ui-select[@ng-model='registrationData.webDevice.osVersionId']//span[@class='btn btn-default form-control ui-select-toggle']");

  public static final Target COMPUTER_LANGUAGE_DROPDOWN = Target.the("dropdown de idioma de computadora")
      .locatedBy(
          "//ui-select[@ng-model='registrationData.webDevice.osLanguageId']//span[@class='btn btn-default form-control ui-select-toggle']");

  // Campos de dispositivo móvil basados en ng-model del HTML real
  public static final Target MOBILE_BRAND_DROPDOWN = Target.the("dropdown de marca de móvil")
      .locatedBy(
          "//ui-select[@ng-model='registrationData.mobileDevice.handsetMakerId']//span[@class='btn btn-default form-control ui-select-toggle']");

  public static final Target MOBILE_MODEL_DROPDOWN = Target.the("dropdown de modelo de móvil")
      .locatedBy(
          "//ui-select[@ng-model='registrationData.mobileDevice.handsetModelId']//span[@class='btn btn-default form-control ui-select-toggle']");

  public static final Target MOBILE_OS_DROPDOWN = Target.the("dropdown de SO móvil")
      .locatedBy(
          "//ui-select[@ng-model='registrationData.mobileDevice.handsetOSId']//span[@class='btn btn-default form-control ui-select-toggle']");

  public static final Target NEXT_LAST_STEP_BUTTON = Target.the("botón Next: Last Step")
      .locatedBy("//button[contains(.,'Next: Last Step')]");

  // Elementos de validación
  public static final Target FIRST_NAME_ERROR = Target.the("error de nombre")
      .located(By.id("firstNameError"));

  public static final Target LAST_NAME_ERROR = Target.the("error de apellido")
      .located(By.id("lastNameError"));

  public static final Target EMAIL_ERROR = Target.the("error de email")
      .located(By.id("emailError"));

  public static final Target BIRTH_DATE_ERROR = Target.the("error de fecha de nacimiento")
      .located(By.id("birthDateError"));

  // Elemento para verificar que estamos en la página de registro
  public static final Target REGISTRATION_TITLE = Target.the("título de registro")
      .locatedBy("//h1[contains(.,'Step 1:') and contains(.,'Tell us about yourself')]");

  // Campos del paso final de registro (contraseña y términos)
  public static final Target PASSWORD_FIELD = Target.the("campo de contraseña")
      .located(By.id("password"));

  public static final Target CONFIRM_PASSWORD_FIELD = Target.the("campo de confirmación de contraseña")
      .located(By.id("confirmPassword"));

  public static final Target TERMS_OF_USE_CHECKBOX = Target.the("checkbox de términos de uso")
      .locatedBy(
          "//span[contains(@class,'checkmark') and contains(@class,'signup-consent__checkbox')][contains(@ng-class,'termOfUse')]");

  public static final Target PRIVACY_POLICY_CHECKBOX = Target.the("checkbox de política de privacidad")
      .locatedBy(
          "//span[contains(@class,'checkmark') and contains(@class,'signup-consent__checkbox')][contains(@ng-class,'privacySetting')]");

  public static final Target COMPLETE_SETUP_BUTTON = Target.the("botón Complete Setup")
      .locatedBy(
          "//button[contains(.,'Complete Setup')] | //button[@id='laddaBtn'] | //button[@ng-click='submitForm(userForm);']");

  // Mensaje de confirmación o siguiente paso
  public static final Target SUCCESS_MESSAGE = Target.the("mensaje de éxito")
      .locatedBy("//div[contains(@class,'alert') or contains(@class,'success')]");

  // Mensaje de confirmación específico después del Step 4
  public static final Target EMAIL_CONFIRMATION_MESSAGE = Target.the("mensaje de confirmación de email")
      .locatedBy(
          "//*[contains(text(),'We are excited that you have found your way to uTest') or contains(text(),'please check your email inbox') or contains(text(),'no-reply@applauseplatform.com')]");
}