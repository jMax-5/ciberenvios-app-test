package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;

public class Constancia {

    public static Question<String> monto() {
        return new TextoDe(ConstanciaPage.MONTO).describedAs("el monto de la constancia");
    }

    public static Question<String> codigo() {
        return new TextoDe(ConstanciaPage.CODIGO).describedAs("el código de la constancia");
    }
}
