package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/** Paso 3 del registro: cupón opcional, método de pago, pagar y aceptar el diálogo. */
public class PagarEnvio implements Task {

    private final String cupon;
    private final String pago;

    public PagarEnvio(String cupon, String pago) {
        this.cupon = cupon;
        this.pago = pago;
    }

    public static PagarEnvio con(String cupon, String pago) {
        return instrumented(PagarEnvio.class, cupon, pago);
    }

    @Override
    @Step("{0} paga el envío con #pago")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(WaitUntil.the(RegistroPage.TOTAL, isVisible()).forNoMoreThan(20).seconds());

        if (!cupon.isEmpty()) {
            actor.attemptsTo(
                    Enter.theValue(cupon).into(RegistroPage.CUPON),
                    OcultarTeclado.siEstaVisible(),
                    Click.on(RegistroPage.APLICAR_CUPON),
                    WaitUntil.the(RegistroPage.CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }

        actor.attemptsTo(
                Click.on(RegistroPage.OPCION.of(pago)),
                Click.on(RegistroPage.CONTINUAR),
                // Al pagar la app pide confirmar el registro
                WaitUntil.the(DialogoPage.ACEPTAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DialogoPage.ACEPTAR),
                WaitUntil.the(ConstanciaPage.CODIGO, isVisible()).forNoMoreThan(20).seconds()
        );
    }
}
