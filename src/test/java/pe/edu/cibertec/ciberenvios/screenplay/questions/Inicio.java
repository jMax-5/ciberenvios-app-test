package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

public class Inicio {

    public static Question<String> saludo() {
        return new TextoDe(InicioPage.SALUDO).describedAs("el saludo de la pantalla de Inicio");
    }
}
