Feature: Escenario 1 - Positivo

  Background:
    Given se ingresa a la pagina de SOAT
    Then valido la carga correcta de la pagina de Interseguro

  @PRUEBA_INTERSEGURO @ESC01 @ESC01_CP01
  Scenario Outline: Usuario valida que se muestre la placa registrada en los contenedores
    When escribo la placa del vehiculo "<Nro_Placa>"
    And presiono el boton "COTIZAR AHORA"
    Then valido que se muestre la placa
    Examples:
      | Nro_Placa |
      | DRT567    |

  @PRUEBA_INTERSEGURO @ESC01 @ESC01_CP02
  Scenario Outline: Usuario adquiere un seguro con el precio mas economico
    When escribo la placa del vehiculo "<Nro_Placa>"
    And presiono el boton "COTIZAR AHORA"
#    And en clase elijo "AUTOMOVIL"
#    And en marca elijo "<Marca>"
#    And selecciono el modelo "<Modelo>"
#    And escojo el uso "PARTICULAR"
    And para la opcion "Clase" elijo "AUTOMOVIL"
    And para la opcion "Marca" elijo "<Marca>"
    And para la opcion "Modelo" elijo "<Modelo>"
    And para la opcion "Uso" elijo "PARTICULAR"
    And escribo el año de "2013"
    And escribo el numero de asientos de "5"
    And para la opcion "Departamento" elijo "AMAZONAS"
    And para la opcion "Provincia" elijo "BAGUA"
    And para la opcion "Distrito" elijo "ARAMANGO"
    And doy click al boton Continuar
    And escribo el numero de documento "76512122"
    And escribo un correo "abc@gmail.com"
    And presiono el boton "IR A PLANES"
    Then selecciono el seguro mas economico
    When completo la informacion adicional
    And presiono el boton de Pagar
    Then valido que se muestre el monto del seguro
    When presiono continuar
    Then valido el monto en el resumen de la compra
    Examples:
      | Nro_Placa | Marca  | Modelo  |
      | FTRU56    | TOYOTA | CALDINA |


