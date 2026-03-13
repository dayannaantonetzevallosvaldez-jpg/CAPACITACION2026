package org.example.ui;
import net.serenitybdd.screenplay.targets.Target;
public class Informacionpago {

    public static final Target campoNombre = Target.the("campo nombre")
            .locatedBy("#first-name");

    public static final Target campoApellido = Target.the("campo apellido")
            .locatedBy("#last-name");

    public static final Target campoCodigoPostal = Target.the("campo código postal")
            .locatedBy("#postal-code");

    public static final Target botonContinuar = Target.the("botón continuar")
            .locatedBy("#continue");

}
