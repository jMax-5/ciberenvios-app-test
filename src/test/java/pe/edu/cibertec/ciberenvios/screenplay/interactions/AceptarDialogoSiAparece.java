package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DialogoPage;

import java.time.Duration;

import static net.serenitybdd.screenplay.Tasks.instrumented;

/**
 * Espera (con una espera explícita, sin pausas fijas) a que aparezca el diálogo de
 * confirmación y lo acepta. Si no aparece, no hace nada: sirve para los envíos que
 * la app rechaza antes de pedir confirmación.
 */
public class AceptarDialogoSiAparece implements Interaction {

    private static final Duration ESPERA = Duration.ofSeconds(3);

    public static AceptarDialogoSiAparece conConfirmacion() {
        return instrumented(AceptarDialogoSiAparece.class);
    }

    @Override
    @Step("{0} acepta el diálogo si aparece")
    public <T extends Actor> void performAs(T actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        try {
            new WebDriverWait(driver, ESPERA)
                    .until(d -> !d.findElements(DialogoPage.ACEPTAR_BY).isEmpty());
            driver.findElement(DialogoPage.ACEPTAR_BY).click();
        } catch (TimeoutException sinDialogo) {
            // la app no pidió confirmación
        }
    }
}
