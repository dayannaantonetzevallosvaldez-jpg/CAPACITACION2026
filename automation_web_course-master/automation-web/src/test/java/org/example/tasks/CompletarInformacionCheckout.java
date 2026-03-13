package org.example.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import net.serenitybdd.screenplay.Task;
import org.example.model.Cliente;
import org.example.ui.Informacionpago;

public class CompletarInformacionCheckout implements Task {


    private final Cliente cliente;

    public CompletarInformacionCheckout(Cliente cliente) {
        this.cliente = cliente;
    }

    public static CompletarInformacionCheckout con(Cliente cliente) {
        return Tasks.instrumented(CompletarInformacionCheckout.class, cliente);
        // Alternativa:
        // return new CompletarInformacionCheckout(cliente);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(Informacionpago.campoNombre, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(cliente.getNombre()).into(Informacionpago.campoNombre),
                Enter.theValue(cliente.getApellido()).into(Informacionpago.campoApellido),
                Enter.theValue(cliente.getCodigoPostal()).into(Informacionpago.campoCodigoPostal),
                Click.on(Informacionpago.botonContinuar)
        );
    }



}
