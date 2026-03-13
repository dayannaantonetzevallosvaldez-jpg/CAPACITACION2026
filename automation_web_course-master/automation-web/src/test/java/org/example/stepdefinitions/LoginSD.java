package org.example.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;
import org.example.model.Cliente;
import org.example.questions.HomeSauceDemoScreenData;
import org.example.questions.Mensajedeconfirmacion;
import org.example.tasks.*;
import org.openqa.selenium.WebDriver;
import static org.hamcrest.Matchers.equalTo;
import java.util.List;
import java.util.Map;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class LoginSD {
    private Actor usuario;

    @Before
    public void setTheStage(){
        OnStage.setTheStage(new OnlineCast());
        usuario = OnStage.theActorCalled("Usuario");
        WebDriver driver = ThucydidesWebDriverSupport.getDriver();
        usuario.can(BrowseTheWeb.with(driver));
    }

    @Given("el usuario se encuentra en la pagina web de saucedemo")
    public void openSauceDemoPage(){
        String base_url = System.getProperty("base_url", "https://www.saucedemo.com/");
        usuario.attemptsTo(OpenPage.atUrl(base_url));
    }

    @When("inicia session con user {string} y password {string}")
    public void iniciaSessionConUserYPassword(String user_name, String password) {
        usuario.attemptsTo(LoginTask.perform(user_name,password));
    }

    @Then("se encuentra en el home de ventas de saucedemo")
    public void seEncuentraEnElHomeDeVentasDeSaucedemo() {
        usuario.attemptsTo(
                Ensure.that(HomeSauceDemoScreenData.isTitleVisible()).isTrue()
        );
    }


    @And("agrego los productos al carrito:")
    public void agregoLosProductosAlCarrito(DataTable dataTable) {
        List<String> productos = dataTable.asList();
        usuario.attemptsTo(Agregarproducto.conNombres(productos));
        usuario.attemptsTo(IrAlCarrito.desdeLaBarra());
    }


    @And("procedo a pagar con la información :")
    public void procedoAPagarConLaInformación(DataTable dataTable) {

        java.util.List<java.util.Map<String, String>> registros = dataTable.asMaps(String.class, String.class);
        java.util.Map<String, String> datos = registros.get(0);

        String nombre = datos.getOrDefault("nombre", "Nombre");
        String apellido = datos.getOrDefault("apellido", "Apellido");
        String codigoPostal = datos.getOrDefault("codigoPostal", "00000");

        Cliente cliente = new Cliente(
                nombre, apellido, codigoPostal
        );

        usuario.attemptsTo(
                RealizarCheckout.desdeElCarrito(),
               CompletarInformacionCheckout.con(cliente),
                FinalizarCompra.enLaVistaResumen()
        );

    }

    @Then("debo ver el mensaje de confirmación {string}")
    public void deboVerElMensajeDeConfirmación(String mensajeEsperado) {
       usuario.should(seeThat(Mensajedeconfirmacion.texto(), equalTo(mensajeEsperado)));
    }
}
