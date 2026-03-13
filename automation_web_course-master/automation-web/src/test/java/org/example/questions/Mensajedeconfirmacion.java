package org.example.questions;


import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import org.example.ui.Paginacomprafinalizada;

public class Mensajedeconfirmacion {

    public static Question<String> texto() {
        return actor -> Text.of(Paginacomprafinalizada.mensajeConfirmacion)
                .answeredBy(actor)
                .trim();
    }
}


