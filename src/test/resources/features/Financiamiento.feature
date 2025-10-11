@Financiamiento
Feature: Financiamiento de usuario
  @financiamientosoles
  Scenario: ingresar al registro
    Given ingresar al browser
    When select la opcion financiamiento
    Then click en precalifica ahora
    Then edita monto en soles

  @financiamiendolares
  Scenario: ingresar al registro
    Given ingresar al browser
    When select la opcion financiamiento
    Then click en precalifica ahora
    Then edita monto en dolares
    * precalifica ahora
    * ingresar "<dni>", "<email>", "<telefono>", "<otrotelefonp>"

