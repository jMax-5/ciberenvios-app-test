package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

public class Detalle {

    public static Question<String> estado() {
        return new TextoDe(DetallePage.ESTADO).describedAs("el estado del envío");
    }

    public static Question<String> codigo() {
        return new TextoDe(DetallePage.CODIGO).describedAs("el código del detalle");
    }

    public static Question<String> mensajeDeAnulacion() {
        return new TextoDe(DetallePage.MENSAJE_DE_ANULACION).describedAs("el mensaje de anulación");
    }

    /** Responde "visible" u "oculto" según el estado del bloque del mapa. */
    public static Question<String> mapaDeLaRuta() {
        return new EstadoDelMapa().describedAs("el mapa de la ruta");
    }

    private static class EstadoDelMapa implements Question<String> {
        @Override
        public String answeredBy(Actor actor) {
            return DetallePage.MAPA.resolveFor(actor).isVisible() ? "visible" : "oculto";
        }
    }
}
