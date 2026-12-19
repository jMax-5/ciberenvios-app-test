package pe.edu.cibertec.ciberenvios.screenplay.ui;

/**
 * Datos comunes de los localizadores. Los xpath necesitan el id completo
 * (paquete:id/nombre); AppiumBy.id() lo completa solo.
 */
public final class Recursos {

    public static final String PAQUETE = "edu.pe.cibertec.ciberenvios";

    private Recursos() {
    }

    public static String id(String nombre) {
        return PAQUETE + ":id/" + nombre;
    }
}
