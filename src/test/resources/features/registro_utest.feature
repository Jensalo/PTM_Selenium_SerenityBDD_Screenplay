      # language: es
@RegistroUTest
Característica: Automatización del registro completo en uTest

      Como un usuario interesado en unirse a uTest
      quiero completar el formulario de registro completo
      para poder crear mi cuenta paso a paso.

        @flujo-completo @smoke
        Escenario: Completar registro completo de uTest - Todos los Steps
            Dado que un usuario se encuentra en la página de registro de uTest
              Y cierra cualquier banner que pueda aparecer
             Cuando diligencia el Step 1 del formulario con los siguientes datos:
                  | Nombre            | Juan         |
                  | Apellido          | Pérez        |
                  | Email             | UNIQUE_EMAIL |
                  | Mes de nacimiento | January      |
                  | Día de nacimiento | 15           |
                  | Año de nacimiento | 1990         |
              Y hace clic en el botón Next: Location
             Entonces debería avanzar al Step 2 del formulario de registro
             Cuando da clic en el botón Next: Devices
             Entonces debería avanzar al Step 3 del formulario de registro
              Y da clic en el botón Next: Last Step
             Entonces debería avanzar al Step 4 del formulario de registro
             Cuando diligencia el Step 4 del formulario con los siguientes datos:
                  | Contraseña           | TestPassword123! |
                  | Confirmar contraseña | TestPassword123! |
              Y acepta los términos de uso y la política de privacidad
              Y hace clic en el botón Complete Setup




