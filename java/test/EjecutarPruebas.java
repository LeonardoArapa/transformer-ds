public class EjecutarPruebas {
    public static void main(String[] args) {
        TestColaInferencia.ejecutar();
        TestPilaHistorial.ejecutar();
        TestMatrizConfusion.ejecutar();
        TestRepositorioEnlazado.ejecutar();
        TestIndiceAbb.ejecutar();
        TestIndiceAvl.ejecutar();
        Check.resumen();
    }
}
