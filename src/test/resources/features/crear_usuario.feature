Feature: Crear usuario PetStore

  @test1
  Scenario: Crear usuario

    When creo el usuario con username "jperez123", firstname "Jessica", lastname "Perez"
    Then el código de respuesta es 200
    And el type es "unknown"