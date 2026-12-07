public class Check {
    private static int pasadas = 0;
    private static int falladas = 0;

    public static void verdadero(boolean condicion, String mensaje) {
        if (condicion) {
            pasadas++;
        } else {
            falladas++;
            System.out.println("  FALLO: " + mensaje);
        }
    }

    public static void igual(int esperado, int real, String mensaje) {
        verdadero(esperado == real, mensaje + " (esperado " + esperado + ", real " + real + ")");
    }

    public static void igual(double esperado, double real, String mensaje) {
        verdadero(Math.abs(esperado - real) < 1e-9, mensaje + " (esperado " + esperado + ", real " + real + ")");
    }

    public static void lanza(Class<? extends Throwable> tipo, Runnable accion, String mensaje) {
        try {
            accion.run();
            verdadero(false, mensaje + " (no lanzo excepcion)");
        } catch (Throwable t) {
            verdadero(tipo.isInstance(t), mensaje + " (lanzo " + t.getClass().getSimpleName() + ")");
        }
    }

    public static void resumen() {
        System.out.println("Pruebas pasadas: " + pasadas + " | falladas: " + falladas);
        if (falladas > 0) {
            System.exit(1);
        }
    }
}
