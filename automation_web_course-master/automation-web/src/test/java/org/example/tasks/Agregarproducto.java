package org.example.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.Tasks;
import org.example.ui.Producto;

import java.util.List;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class Agregarproducto implements Task{


    private final List<String> productos;

    public Agregarproducto(List<String> productos) {
        this.productos = productos;
    }

    public static Agregarproducto conNombres(List<String> productos) {
        return Tasks.instrumented(Agregarproducto.class, productos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Asegura que estás en la página de productos
        actor.attemptsTo(
                WaitUntil.the(Producto.tituloProductos, isVisible()).forNoMoreThan(10).seconds()
        );

        for (String producto : productos) {
            actor.attemptsTo(
                    Scroll.to(Producto.botonAgregarProducto(producto)),
                    WaitUntil.the(Producto.botonAgregarProducto(producto), isClickable()).forNoMoreThan(10).seconds(),
                    Click.on(Producto.botonAgregarProducto(producto))
            );
        }
    }




}

