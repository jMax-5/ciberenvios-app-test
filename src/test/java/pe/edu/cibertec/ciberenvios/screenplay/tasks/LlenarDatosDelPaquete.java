package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Paso 1 del registro: destino, peso y servicio. */
public class LlenarDatosDelPaquete implements Task {

    private final String destino;
    private final String peso;
    private final String servicio;

    public LlenarDatosDelPaquete(String destino, String peso, String servicio) {
        this.destino = destino;
        this.peso = peso;
        this.servicio = servicio;
    }

    public static LlenarDatosDelPaquete con(String destino, String peso, String servicio) {
        return instrumented(LlenarDatosDelPaquete.class, destino, peso, servicio);
    }

    @Override
    @Step("{0} llena los datos del paquete (destino #destino, #peso kg, servicio #servicio)")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(RegistroPage.DESTINO, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(RegistroPage.DESTINO),
                WaitUntil.the(RegistroPage.OPCION_DE_DESTINO.of(destino), isVisible())
                        .forNoMoreThan(10).seconds(),
                Click.on(RegistroPage.OPCION_DE_DESTINO.of(destino)),
                Enter.theValue(peso).into(RegistroPage.PESO),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.OPCION.of(servicio)),
                Click.on(RegistroPage.CONTINUAR)
        );
    }
}
