Feature: Ingreso de datos de usuario para solicitud de préstamo

  Scenario Outline: El usuario ingresa sus datos personales correctamente
    Given el usuario accede al formulario de solicitud de préstamo
    When el usuario ingresa el "<DNI>"
    And el usuario ingresa el correo  "<correo>"
    And el usuario ingresa el "telefono"
    And el usuario ingresa otro "telefono2"

    Examples:
      | DNI      | correo          | telefono | telefono2 |
      | 22222222 | uno@yopmail.com | 12222222 | 222222222 |

