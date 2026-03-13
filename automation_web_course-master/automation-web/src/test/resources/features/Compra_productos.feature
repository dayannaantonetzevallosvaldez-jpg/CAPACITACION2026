Feature: Compra de productos en SauceDemo

  @CP1_compras
  Scenario: Seleccionar productos y completar la compra
    Given el usuario se encuentra en la pagina web de saucedemo
    When inicia session con user "standard_user" y password "secret_sauce"
    And agrego los productos al carrito:
  | Sauce Labs Backpack |
  | Sauce Labs Bike Light |
  And procedo a pagar con la información :
  | nombre   | apellido | codigoPostal |
  | Dayanna  | Zevallos  | 15823        |
  Then debo ver el mensaje de confirmación "Thank you for your order!"

