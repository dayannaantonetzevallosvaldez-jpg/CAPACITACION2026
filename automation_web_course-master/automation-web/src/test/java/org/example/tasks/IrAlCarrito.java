package org.example.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.ui.Producto;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;


public class IrAlCarrito implements Task {


    public IrAlCarrito() {}

    public static IrAlCarrito desdeLaBarra() {
        return Tasks.instrumented(IrAlCarrito.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(Producto.iconoCarrito, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(Producto.iconoCarrito)
        );
    }
}

