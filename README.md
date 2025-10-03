# Automatización uTest - Serenity BDD con Screenplay

Este proyecto automatiza la funcionalidad de hacer clic en el botón "Join Now" de la página principal de uTest utilizando:

- **Selenium WebDriver** para la automatización del navegador
- **Serenity BDD** para reportes y gestión de pruebas
- **Screenplay Pattern** para un código más mantenible y legible
- **Cucumber** con **Gherkin en español** para especificaciones BDD
- **JUnit** como framework de testing
- **Gradle** para gestión de dependencias

## Estructura del Proyecto

```
proyecto/
├── build.gradle              # Configuración de dependencias y tasks
├── serenity.conf            # Configuración de Serenity BDD
├── gradlew.bat              # Script de Gradle para Windows
├── gradle/wrapper/          # Archivos del wrapper de Gradle
├── src/
│   ├── main/java/com/utest/starter/  # Código de aplicación principal
│   │   ├── questions/              # Questions para verificaciones
│   │   │   └── CurrentUrl.java
│   │   ├── tasks/                  # Tasks del patrón Screenplay
│   │   │   ├── NavigateToUTest.java
│   │   │   ├── ClickJoinNow.java
│   │   │   ├── FillRegistrationForm.java
│   │   │   ├── FillRegistrationStep1.java
│   │   │   ├── FillRegistrationStep2.java
│   │   │   ├── FillRegistrationStep3.java
│   │   │   ├── FillRegistrationStep4.java
│   │   │   ├── AcceptTermsAndConditions.java
│   │   │   └── CloseBanner.java
│   │   └── ui/                     # Elementos de UI (Page Objects)
│   │       ├── UTestHomePage.java
│   │       └── UTestRegistrationPage.java
│   └── test/
│       ├── java/com/utest/starter/
│       │   ├── TestRunner.java           # Runner principal de Cucumber
│       │   ├── hooks/                  # Hooks de configuración
│       │   │   └── WebDriverSetupHooks.java
│       │   └── stepdefinitions/        # Step Definitions de Cucumber
│       │       └── RegistroUTestStepDefinitions.java
│       └── resources/features/
│           └── registro_utest.feature   # Escenarios en Gherkin español
```

## Prerrequisitos

- **Java 11 o superior**
- **Chrome** instalado (se descarga ChromeDriver automáticamente)
- **Conexión a internet** para descargar dependencias

## Ejecución

### Ejecutar todas las pruebas smoke:

```cmd
gradlew.bat clean test
```

### Ejecutar solo las pruebas smoke:

```cmd
gradlew.bat smoke
```

### Ejecutar pruebas de regresión:

```cmd
gradlew.bat regression
```

### Generar reportes de Serenity:

```cmd
gradlew.bat reports
```

## Reportes

Los reportes se generan automáticamente en:

- **Cucumber**: `target/cucumber-reports/`
- **Serenity**: `target/site/serenity/`

## Configuración

### Browser Configuration

El proyecto está configurado para usar Chrome por defecto. Para cambiar el navegador, modifica el archivo `serenity.conf`:

```hocon
webdriver {
    driver = firefox  # o edge, safari, etc.
}
```

### Timeouts

Los timeouts están configurados en `serenity.conf` y pueden ajustarse según necesidades:

```hocon
webdriver {
    wait.for.timeout = 10000
    timeouts {
        defaultElementWait = 10000
        defaultPageWait = 30000
    }
}
```

## Patrón Screenplay

Este proyecto utiliza el patrón Screenplay que organiza el código en:

- **Actors**: Quién realiza las acciones
- **Tasks**: Qué quiere hacer el actor (nivel de negocio) - _Implementado en tasks/_
- **Questions**: Qué quiere saber el actor - _Implementado en questions/_
- **Page Objects**: Elementos de UI - _Implementado en ui/_

## Tags de Cucumber

- `@smoke`: Pruebas críticas básicas
- `@registro`: Pruebas relacionadas con el proceso de registro

## Troubleshooting

1. **Error de ChromeDriver**: El proyecto usa WebDriverManager para descargar automáticamente el driver
2. **Timeouts**: Ajustar los valores en `serenity.conf` si las páginas cargan lentamente
3. **Selectores**: Los selectores en `UTestHomePage.java` pueden necesitar actualizarse si la página cambia
