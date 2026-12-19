package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IrAlInicio implements Task {

    public static IrAlInicio desdeLaConstancia() {
        return instrumented(IrAlInicio.class);
    }

    @Override
    @Step("{0} sale de la constancia y va al inicio")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(ConstanciaPage.IR_AL_INICIO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ConstanciaPage.IR_AL_INICIO),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
