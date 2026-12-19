package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class InicioPage {

    public static final Target SALUDO = Target.the("saludo de bienvenida")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static final Target CODIGO_DE_ENVIO = Target.the("campo código de envío")
            .located(AppiumBy.id("inp_codigo"));

    public static final Target RASTREAR = Target.the("botón Rastrear")
            .located(AppiumBy.id("btn_rastrear"));

    public static final Target ENVIAR_PAQUETE = Target.the("botón Enviar paquete")
            .located(AppiumBy.id("btn_enviar"));
}
