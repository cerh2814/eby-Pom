Feature: Register tipo de documento

@registrarCE
  Scenario Outline: ingresar al registro con diferentes tipos de documento

    Given ingresado al browser
    When click en registro
    Then  pagina de registro
    Then el usuario selecciona el tipo de documento "<tipoDocumento>"
    Then el usuario registra su "<NroDocumento>" "<Nombre>""<ApellidoPaterno>""<ApellidoMaterno>""<Telefono>""<Correo>""<pass>" "<repass>"
    Then aceptar condiciones
    Then click en el boton registrar
    Then validar que el usuario se haya registrado correctamente

    Examples:
      | tipoDocumento | NroDocumento | Nombre | ApellidoPaterno | ApellidoMaterno | Telefono | Correo          | pass        | repass      |
      | ce            | 544444444    | Ana    | Perez           | Silva           | 12345678 | uno@yopmail.com | 781783cerhC | 781783cerhC |


  @RegistrarVolver
  Scenario Outline:
    Given ingresado al browser
    When click en registro
    Then  pagina de registro
    Then el usuario selecciona el tipo de documento "<tipoDocumento>"
    Then el usuario registra su "<NroDocumento>" "<Nombre>""<ApellidoPaterno>""<ApellidoMaterno>""<Telefono>""<Correo>""<pass>" "<repass>"
    Then aceptar condiciones
    Then click en el boton registrar
    Then validar que el usuario se haya registrado correctamente
    #Then boton a editar

    Examples:
      | tipoDocumento | NroDocumento | Nombre | ApellidoPaterno | ApellidoMaterno | Telefono | Correo          | pass        | repass      |
      | ce            | 544444444    | Ana    | Perez           | Silva           | 12345678 | uno@yopmail.com | 781783cerhC | 781783cerhC |





