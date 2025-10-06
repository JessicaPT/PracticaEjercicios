Feature: Inicio de sesion

  @login
  Scenario: Iniciar sesion con usuario y contraseña
    Given estoy en la pagina de mascotas
    When inicio sesion con el username "scp123" y la contraseña ""
    Then el codigo de respuesta de inicio de sesion es 200