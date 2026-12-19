package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import java.util.List;

public class Login {

    public static Question<String> titulo() {
        return Text.of(LoginPage.TITULO).describedAs("el título del login");
    }

    public static Question<String> mensajeDeError() {
        return new MensajeDeError().describedAs("el mensaje de error del login");
    }

    private static class MensajeDeError implements Question<String> {

        private static final List<Target> ERRORES = List.of(
                LoginPage.ERROR_USUARIO, LoginPage.ERROR_CLAVE, LoginPage.ERROR_LOGIN);

        @Override
        public String answeredBy(Actor actor) {
            for (Target error : ERRORES) {
                try {
                    String texto = new TextoDe(error).answeredBy(actor);
                    if (!texto.isEmpty()) {
                        return texto;
                    }
                } catch (RuntimeException e) {
                    // el error no está en pantalla: se revisa el siguiente
                }
            }
            return "";
        }
    }
}