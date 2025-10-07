Feature: Navegación básica en Prestamype
@navegacion
  Scenario: Navegar, refrescar y retroceder
    Given El usuario abre el navegador en la página principal
    When El usuario refresca la página
    And El usuario retrocede en el navegador
    Then El usuario cierra el navegador