Feature: Escenario 1 - Negativo

  Background:
    Given se ingresa a la pagina de SOAT
    Then valido la carga correcta de la pagina de Interseguro

  @PRUEBA_INTERSEGURO @ESC02 @ESC02_CP03
  Scenario Outline: Usuario valida que campo obligatorio pida seis caracteres
    When escribo la placa del vehiculo "<Nro_Placa>"
    And presiono el boton "COTIZAR AHORA"
    Then valido el mensaje de error por caracteres diferente de 6
    Examples:
      | Nro_Placa |
      | KJ23      |

  @PRUEBA_INTERSEGURO @ESC02 @ESC02_CP04
  Scenario Outline: Usuario valida que no se ofrecen precios para un CAMION ALYER AL-2007-003
    When escribo la placa del vehiculo "<Nro_Placa>"
    And presiono el boton "COTIZAR AHORA"
    #And en clase elijo "AUTOMOVIL"
    #And en marca elijo "<Marca>"
    #And selecciono el modelo "<Modelo>
    And para la opcion "Clase" elijo "CAMION"
    And para la opcion "Marca" elijo "<Marca>"
    And para la opcion "Modelo" elijo "<Modelo>"
    And para la opcion "Uso" elijo "PARTICULAR"
    And escribo el año de "2020"
    And escribo el numero de asientos de "10"
    And para la opcion "Departamento" elijo "AMAZONAS"
    And para la opcion "Provincia" elijo "BAGUA"
    And para la opcion "Distrito" elijo "ARAMANGO"
    And doy click al boton Continuar
    And escribo el numero de documento "86434211"
    And escribo un correo "abc@gmail.com"
    And presiono el boton "IR A PLANES"
    Then valido el mensaje de que no hay precios
    Examples:
      | Nro_Placa | Marca | Modelo      |
      | Z95YFH    | ALYER | AL-2007-003 |