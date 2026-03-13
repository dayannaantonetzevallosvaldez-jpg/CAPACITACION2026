package org.example.tasks;



import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isEnabled;


import net.serenitybdd.screenplay.Task;
import org.example.ui.Carrito;

public class RealizarCheckout implements Task {


    public RealizarCheckout() {}

    public static RealizarCheckout desdeElCarrito() {
        return Tasks.instrumented(RealizarCheckout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(Carrito.botonCheckout, isEnabled()).forNoMoreThan(10).seconds(),
                Click.on(Carrito.botonCheckout)
        );
    }




}
