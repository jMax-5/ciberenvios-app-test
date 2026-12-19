package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/** Lee el código de la constancia y lo guarda en la memoria del actor (remember). */
public class GuardarCodigoDelEnvio implements Task {

    public static final String CODIGO_DEL_ENVIO = "codigoDelEnvio";

    public static GuardarCodigoDelEnvio deLaConstancia() {
        return instrumented(GuardarCodigoDelEnvio.class);
    }

    @Override
    @Step("{0} guarda el código de la constancia")
    public <T extends Actor> void performAs(T actor) {
        String codigo = Constancia.codigo().answeredBy(actor);
        actor.remember(CODIGO_DEL_ENVIO, codigo);
    }
}
