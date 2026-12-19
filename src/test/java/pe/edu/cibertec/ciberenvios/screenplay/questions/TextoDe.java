package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

/** Lee el texto de un elemento quitando espacios (incluidos los no separables). */
class TextoDe implements Question<String> {

    private final Target elemento;

    TextoDe(Target elemento) {
        this.elemento = elemento;
    }

    @Override
    public String answeredBy(Actor actor) {
        String texto = Text.of(elemento).answeredBy(actor);
        return texto == null ? "" : texto.replace('\u00A0', ' ').trim();
    }
}
