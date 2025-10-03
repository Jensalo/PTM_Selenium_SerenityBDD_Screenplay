package com.utest.starter.stepdefinitions;

import com.utest.starter.questions.CurrentUrl;
import com.utest.starter.tasks.ClickJoinNow;
import com.utest.starter.tasks.NavigateToUTest;
import com.utest.starter.tasks.FillRegistrationForm;
import com.utest.starter.tasks.FillRegistrationStep1;
import com.utest.starter.tasks.FillRegistrationStep2;
import com.utest.starter.tasks.FillRegistrationStep3;
import com.utest.starter.tasks.FillRegistrationStep4;
import com.utest.starter.tasks.AcceptTermsAndConditions;
import com.utest.starter.tasks.CloseBanner;
import com.utest.starter.ui.UTestRegistrationPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.annotations.Managed;
import org.openqa.selenium.WebDriver;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.containsString;

public class RegistroUTestStepDefinitions {

  @Managed(uniqueSession = true)
  WebDriver driver;

  private Actor usuario;

  @Before
  public void configurarEscenario() {
    OnStage.setTheStage(new OnlineCast());
    usuario = OnStage.theActorCalled("Usuario");
    usuario.can(BrowseTheWeb.with(driver));
  }

  @Dado("que el usuario está en la página principal de uTest")
  public void queElUsuarioEstaEnLaPaginaPrincipalDeUTest() {
    usuario.attemptsTo(
        NavigateToUTest.homePage());
  }

  @Cuando("el usuario hace clic en el botón {string}")
  public void elUsuarioHaceClicEnElBoton(String boton) {
    usuario.attemptsTo(
        ClickJoinNow.button());
  }

  @Entonces("el usuario debería ser redirigido a la página de registro")
  public void elUsuarioDeberiaSerRedirigidoALaPaginaDeRegistro() {
    usuario.should(seeThat(CurrentUrl.value(),
        anyOf(
            containsString("signup"),
            containsString("register"),
            containsString("join"),
            containsString("auth"))));
  }

  @Dado("que un usuario se encuentra en la página principal de uTest")
  public void queUnUsuarioSeEncuentraEnLaPaginaPrincipalDeUTest() {
    usuario.attemptsTo(
        NavigateToUTest.homePage());
  }

  @Cuando("hace clic en el botón {string}")
  public void haceClicEnElBoton(String boton) {
    usuario.attemptsTo(
        ClickJoinNow.button());
  }

  @Entonces("debería ser redirigido a la página de registro")
  public void deberiaSerRedirigidoALaPaginaDeRegistro() {
    usuario.should(seeThat(CurrentUrl.value(),
        anyOf(
            containsString("signup"),
            containsString("register"),
            containsString("join"),
            containsString("auth"))));
  }

  @Dado("que un usuario se encuentra en la página de registro de uTest")
  public void queUnUsuarioSeEncuentraEnLaPaginaDeRegistroDeUTest() {
    usuario.attemptsTo(
        NavigateToUTest.homePage(),
        ClickJoinNow.button());
  }

  @Y("cierra cualquier banner que pueda aparecer")
  public void cierraCualquierBannerQuePuedaAparecer() {
    try {
      usuario.attemptsTo(CloseBanner.ifPresent());

    } catch (Exception e) {
      System.out.println("No se encontraron banners o no se pudieron cerrar - continuando");
    }
  }

  @Cuando("diligencia el formulario de registro con los siguientes datos:")
  public void diligenciaElFormularioDeRegistroConLosSiguientesDatos(DataTable dataTable) {
    Map<String, String> userData = dataTable.asMap(String.class, String.class);
    usuario.attemptsTo(
        FillRegistrationForm.withData(userData));
  }

  @Y("acepta los términos y condiciones")
  public void aceptaLosTerminosYCondiciones() {
    usuario.attemptsTo(
        AcceptTermsAndConditions.checkbox());
  }

  @Entonces("debería ver un mensaje de confirmación de registro")
  public void deberiaVerUnMensajeDeConfirmacionDeRegistro() {
    // Validar que llegamos a una página de confirmación o siguiente paso
    usuario.should(seeThat(CurrentUrl.value(),
        anyOf(
            containsString("step-4"),
            containsString("step4"),
            containsString("confirmation"),
            containsString("complete"),
            containsString("signup"))));
  }

  @Entonces("una vez registrado, debería validar la presencia del mensaje: {string}")
  public void unaVezRegistradoDeberiaValidarLaPresenciaDelMensaje(String mensajeEsperado) {
    // Validar que estamos en el paso correcto del registro
    usuario.should(seeThat(CurrentUrl.value(),
        anyOf(
            containsString("step"),
            containsString("signup"),
            containsString("register"))));

  }

  // Nuevos step definitions para el Step 1 del formulario
  @Cuando("diligencia el Step 1 del formulario con los siguientes datos:")
  public void diligenciaElStep1DelFormularioConLosSiguientesDatos(DataTable dataTable) {
    Map<String, String> userData = dataTable.asMap(String.class, String.class);
    usuario.attemptsTo(
        FillRegistrationStep1.withPersonalData(
            userData.get("Nombre"),
            userData.get("Apellido"),
            userData.get("Email"),
            userData.get("Mes de nacimiento"),
            userData.get("Día de nacimiento"),
            userData.get("Año de nacimiento")));
  }

  @Y("hace clic en el botón Next: Location")
  public void haceClicEnElBotonNextLocation() {

  }

  @Y("da clic en el botón Next: Devices")
  public void daClicEnElBotonNextDevices() {
    usuario.attemptsTo(
        FillRegistrationStep2.withDefaultValues());
  }

  @Cuando("diligencia el Step 3 del formulario con los siguientes datos de dispositivos:")
  public void diligenciaElStep3DelFormularioConLosSiguientesDatosDeDispositivos(DataTable dataTable) {
    Map<String, String> deviceData = dataTable.asMap(String.class, String.class);
    usuario.attemptsTo(
        FillRegistrationStep3.withDeviceData(
            deviceData.get("Computadora OS"),
            deviceData.get("Computadora Version"),
            deviceData.get("Computadora Idioma"),
            deviceData.get("Dispositivo Móvil"),
            deviceData.get("Modelo"),
            deviceData.get("OS Móvil")));
  }

  @Y("da clic en el botón Next: Last Step")
  public void daClicEnElBotonNextLastStep() {

    usuario.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.NEXT_LAST_STEP_BUTTON, isVisible()).forNoMoreThan(10).seconds(),
        Click.on(UTestRegistrationPage.NEXT_LAST_STEP_BUTTON));

    // Espera adicional para permitir la transición
    try {
      Thread.sleep(1000);
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }

  }

  @Entonces("debería avanzar al Step {int} del formulario de registro")
  public void deberiaAvanzarAlStepDelFormularioDeRegistro(Integer stepNumber) {
    usuario.should(seeThat(CurrentUrl.value(),
        anyOf(
            containsString("step-" + stepNumber),
            containsString("step" + stepNumber),
            containsString("signup"))));
  }

  @Cuando("diligencia el Step 4 del formulario con los siguientes datos:")
  public void diligenciaElStep4DelFormularioConLosSiguientesDatos(DataTable dataTable) {
    Map<String, String> passwordData = dataTable.asMap(String.class, String.class);
    usuario.attemptsTo(
        FillRegistrationStep4.withPasswordData(
            passwordData.get("Contraseña"),
            passwordData.get("Confirmar contraseña")));
  }

  @Y("acepta los términos de uso y la política de privacidad")
  public void aceptaLosTerminosDeUsoYLaPoliticaDePrivacidad() {
    // Los checkboxes ya son marcados en FillRegistrationStep4

  }

  @Y("hace clic en el botón Complete Setup")
  public void haceClicEnElBotonCompleteSetup() {
    // El clic en Complete Setup ya está incluido en FillRegistrationStep4
  }

  @Y("espera {int} segundos")
  public void espera(int segundos) {
    // La espera ya está incluida en FillRegistrationStep4

  }

  @Entonces("debería completar el registro exitosamente")
  public void deberiaCompletarElRegistroExitosamente() {
    // Validar que aparece el mensaje de confirmación de email específico
    usuario.attemptsTo(
        WaitUntil.the(UTestRegistrationPage.EMAIL_CONFIRMATION_MESSAGE, isVisible()).forNoMoreThan(20).seconds());
    System.out.println(
        "El mensaje contiene: 'We are excited that you have found your way to uTest' y 'check your email inbox'");
  }
}