Feature: Escenario 1 - Positivo

  Background:
    Given se ingresa a la pagina de SOAT
    Then valido la carga correcta de la pagina de Interseguro

  @PRUEBA_INTERSEGURO @ESC01 @ESC01_CP01
  Scenario Outline: Usuario valida que no se ofrecen precios para un MAGERSA modelo CRONER LKE
    When escribo la placa del vehiculo "<Nro_Placa>"
    And presiono el boton "COTIZAR AHORA"
    And en clase elijo "AUTOMOVIL"
    And en marca elijo "<Marca>"
    And selecciono el modelo "<Modelo>"
    And escojo el uso "PARTICULAR"
    And escribo el año de "2013"
    And completo el resto de los datos del vehiculo
    And presiono el boton "CONTINUAR"
    And escribo el numero de documento "7651212"
    And escribo un correo "abc@gmail.com"
    And presiono el boton "IR A PLANES"
    Then valido el mensaje de que no hay precios

    Examples:
      | Nro_Placa | Marca   | Modelo     |
      | A23D23    | MAGERSA | CRONER LKE |

  @PRUEBA_INTERSEGURO @ESC01 @ESC01_CP02
  Scenario Outline: Usuario adquiere un seguro con el precio mas economico
    When escribo la placa del vehiculo "<Nro_Placa>"
    And presiono el boton "COTIZAR AHORA"
    And en clase elijo "AUTOMOVIL"
    And en marca elijo "<Marca>"
    And selecciono el modelo "<Modelo>"
    And escojo el uso "PARTICULAR"
    And escribo el año de "2013"
    And completo el resto de los datos del vehiculo
    And presiono el boton "CONTINUAR"
    And escribo el numero de documento "7651212"
    And escribo un correo "abc@gmail.com"
    And presiono el boton "IR A PLANES"
    Then selecciono el seguro mas economico
    When completo la informacion adicional
    And presiono el boton "IR A PAGAR"

    Examples:
      | Nro_Placa | Marca  | Modelo  |
      | A23D23    | TOYOTA | CALDINA |
