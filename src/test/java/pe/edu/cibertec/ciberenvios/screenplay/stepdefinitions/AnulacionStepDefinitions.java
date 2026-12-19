package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.aceptandoElDialogo());
    }

    @When("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.intentando());
    }

    @Then("debería ver el aviso {string}")
    public void deberiaVerElAviso(String aviso) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(DetallePage.MENSAJE_DE_ANULACION, containsText(aviso))
                        .forNoMoreThan(10).seconds(),
                Ensure.that(Detalle.mensajeDeAnulacion()).isEqualTo(aviso)
        );
    }
}
