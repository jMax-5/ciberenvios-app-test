package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DialogoPage {

    /** Botón positivo (Aceptar) de los diálogos de confirmación. */
    public static final By ACEPTAR_BY = AppiumBy.id("android:id/button1");

    public static final Target ACEPTAR = Target.the("botón Aceptar del diálogo")
            .located(ACEPTAR_BY);
}
