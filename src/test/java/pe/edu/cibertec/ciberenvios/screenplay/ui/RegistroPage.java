package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroPage {

    // Paso 1: paquete
    public static final Target DESTINO = Target.the("lista de destinos")
            .located(AppiumBy.id("spn_destino"));

    public static final Target OPCION_DE_DESTINO = Target.the("destino {0}")
            .locatedBy("//*[@resource-id='" + Recursos.id("lbl_spinner_opcion")
                    + "' and @text='{0}']");

    public static final Target PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));

    /** Servicio, entrega y método de pago son tarjetas con un título: se eligen por su texto. */
    public static final Target OPCION = Target.the("opción {0}")
            .locatedBy("//*[@resource-id='" + Recursos.id("lbl_opcion_titulo")
                    + "' and @text='{0}']");

    // Paso 2: destinatario
    public static final Target DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    // Paso 3: pago
    public static final Target TOTAL = Target.the("total del resumen")
            .located(AppiumBy.id("lbl_resumen_total"));

    public static final Target CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target APLICAR_CUPON = Target.the("botón Aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target CUPON_APLICADO = Target.the("aviso de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    // Botón fijo: Continuar (pasos 1 y 2) y Pagar (paso 3)
    public static final Target CONTINUAR = Target.the("botón Continuar / Pagar")
            .located(AppiumBy.id("btn_continuar"));
}
