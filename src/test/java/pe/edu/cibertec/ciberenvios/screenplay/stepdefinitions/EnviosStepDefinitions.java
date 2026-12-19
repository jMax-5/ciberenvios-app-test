package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.GuardarCodigoDelEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IrAlInicio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnviosStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(DataTable tabla) {
        Map<String, String> datos = tabla.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(RegistrarEnvio.con(datos));
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstancia(String monto) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ConstanciaPage.MONTO, isVisible()).forNoMoreThan(20).seconds(),
                Ensure.that(Constancia.monto()).isEqualTo(monto)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(GuardarCodigoDelEnvio.CODIGO_DEL_ENVIO);
        actor.attemptsTo(
                IrAlInicio.desdeLaConstancia(),
                RastrearEnvio.conElCodigo(codigo)
        );
    }

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conElCodigo(codigo));
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.ESTADO, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.estado()).isEqualTo(estado)
        );
    }

    @Then("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        Actor actor = theActorInTheSpotlight();
        String codigo = actor.recall(GuardarCodigoDelEnvio.CODIGO_DEL_ENVIO);
        actor.attemptsTo(Ensure.that(Detalle.codigo()).isEqualTo(codigo));
    }

    @Then("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.MAPA, isVisible()).forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.mapaDeLaRuta()).isEqualTo("visible")
        );
    }
}
