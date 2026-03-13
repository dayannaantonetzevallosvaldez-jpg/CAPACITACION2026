package org.example.ui;

import net.serenitybdd.screenplay.targets.Target;

public class Producto {

    public static final Target iconoCarrito = Target.the("icono del carrito")
            .locatedBy(".shopping_cart_link");


    public static final Target tituloProductos = Target.the("título de la página Producto")
            .locatedBy(".title");

    public static Target botonAgregarProducto(String nombre) {
        return Target.the("botón agregar producto " + nombre)
                .locatedBy("//div[@class='inventory_item' and .//div[text()='{0}']]//button[contains(@id,'add-to-cart')]")
                .of(nombre);
    }

}
