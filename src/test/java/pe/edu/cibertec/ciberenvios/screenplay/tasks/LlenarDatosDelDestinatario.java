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

/** Paso 2 del registro: destinatario, DNI, celular y tipo de entrega. */
public class LlenarDatosDelDestinatario implements Task {

    private static final String ENTREGA_A_DOMICILIO = "Entrega a domicilio";

    private final String destinatario;
    private final String dni;
    private final String celular;
    private final String entrega;
    private final String direccion;

    public LlenarDatosDelDestinatario(String destinatario, String dni, String celular,
                                      String entrega, String direccion) {
        this.destinatario = destinatario;
        this.dni = dni;
        this.celular = celular;
        this.entrega = entrega;
        this.direccion = direccion;
    }

    public static LlenarDatosDelDestinatario con(String destinatario, String dni, String celular,
                                                 String entrega, String direccion) {
        return instrumented(LlenarDatosDelDestinatario.class,
                destinatario, dni, celular, entrega, direccion);
    }

    @Override
    @Step("{0} llena los datos del destinatario #destinatario con entrega '#entrega'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(RegistroPage.DESTINATARIO, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(destinatario).into(RegistroPage.DESTINATARIO),
                Enter.theValue(dni).into(RegistroPage.DNI),
                Enter.theValue(celular).into(RegistroPage.CELULAR),
                OcultarTeclado.siEstaVisible(),
                Click.on(RegistroPage.OPCION.of(entrega))
        );
        // El campo de dirección solo aparece cuando se elige la entrega a domicilio
        if (ENTREGA_A_DOMICILIO.equals(entrega)) {
            actor.attemptsTo(
                    WaitUntil.the(RegistroPage.DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(direccion).into(RegistroPage.DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        }
        actor.attemptsTo(Click.on(RegistroPage.CONTINUAR));
    }
}
