package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

/**
 * Registra un envío completo (paquete, destinatario y pago) a partir de la tabla de datos
 * del feature y deja el código de la constancia en la memoria del actor.
 * Las preguntas 2 y 3 la reutilizan.
 */
public class RegistrarEnvio implements Task {

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio con(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío a #datos")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(InicioPage.ENVIAR_PAQUETE, isVisible()).forNoMoreThan(20).seconds(),
                Click.on(InicioPage.ENVIAR_PAQUETE),
                LlenarDatosDelPaquete.con(
                        datos.get("destino"), datos.get("peso"), datos.get("servicio")),
                LlenarDatosDelDestinatario.con(
                        datos.get("destinatario"), datos.get("dni"), datos.get("celular"),
                        datos.get("entrega"), datos.getOrDefault("direccion", "")),
                PagarEnvio.con(datos.getOrDefault("cupon", ""), datos.get("pago")),
                GuardarCodigoDelEnvio.deLaConstancia()
        );
    }
}
