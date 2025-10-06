Feature: consulta una mascota

  @consultaMascota
  Scenario Outline: consulta una Mascota por id

    When estoy en la página de mascotas
    Then hago la consulta de la mascota con el id <idMascota>
    And el código de la respuesta de mascota es <statusCode>

    Examples:
      | idMascota | statusCode |
      | 2         | 200        |
      | 3         | 200        |
      | 7000      | 404        |