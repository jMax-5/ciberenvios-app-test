package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.AceptarDialogoSiAparece;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.containsText;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Anula el envío que se está viendo en la pantalla de detalle. */
public class AnularEnvio implements Task {

    private final Boolean conExito;

    public AnularEnvio(Boolean conExito) {
        this.conExito = conExito;
    }

    /** Anula un envío registrado: acepta el diálogo y espera el estado "Anulado". */
    public static AnularEnvio aceptandoElDialogo() {
        return instrumented(AnularEnvio.class, Boolean.TRUE);
    }

    /** Intenta anular un envío que la app no deja anular (el mensaje se verifica aparte). */
    public static AnularEnvio intentando() {
        return instrumented(AnularEnvio.class, Boolean.FALSE);
    }

    @Override
    @Step("{0} anula el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(DetallePage.ANULAR));
        if (conExito) {
            actor.attemptsTo(
                    WaitUntil.the(DialogoPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(DialogoPage.ACEPTAR),
                    WaitUntil.the(DetallePage.ESTADO, containsText("Anulado")).forNoMoreThan(10).seconds()
            );
        } else {
            actor.attemptsTo(AceptarDialogoSiAparece.conConfirmacion());
        }
    }
}
