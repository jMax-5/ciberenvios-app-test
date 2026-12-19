package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.Given;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class SesionStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.con("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
