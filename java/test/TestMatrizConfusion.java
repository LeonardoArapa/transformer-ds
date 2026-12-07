import array.MatrizConfusion;

public class TestMatrizConfusion {
    public static void ejecutar() {
        System.out.println("TestMatrizConfusion");

        Check.lanza(IllegalArgumentException.class, () -> new MatrizConfusion(0), "numClases = 0");

        MatrizConfusion m = new MatrizConfusion(3);
        Check.igual(0, m.total(), "total inicial");
        Check.igual(0.0, m.accuracy(), "accuracy sin datos");
        Check.lanza(IllegalArgumentException.class, () -> m.registrar(3, 0), "real fuera de rango");
        Check.lanza(IllegalArgumentException.class, () -> m.registrar(0, -1), "predicho fuera de rango");

        // real 0: 2 aciertos y 1 error hacia 1
        m.registrar(0, 0);
        m.registrar(0, 0);
        m.registrar(0, 1);
        // real 1: 1 acierto
        m.registrar(1, 1);
        // real 2: 1 error hacia 0 y 1 acierto
        m.registrar(2, 0);
        m.registrar(2, 2);

        Check.igual(6, m.total(), "total");
        Check.igual(4, m.aciertos(), "aciertos (diagonal)");
        Check.igual(4.0 / 6.0, m.accuracy(), "accuracy");
        Check.igual(2, m.obtener(0, 0), "celda [0][0]");
        Check.igual(1, m.obtener(0, 1), "celda [0][1]");
        Check.igual(3, m.soporte(0), "soporte clase 0 (suma de fila)");
        Check.igual(3, m.predichos(0), "predichos clase 0 (suma de columna)");

        Check.igual(2.0 / 3.0, m.precision(0), "precision clase 0");
        Check.igual(2.0 / 3.0, m.recall(0), "recall clase 0");
        Check.igual(2.0 / 3.0, m.f1(0), "f1 clase 0");
        Check.igual(0.5, m.precision(1), "precision clase 1");
        Check.igual(1.0, m.recall(1), "recall clase 1");
        Check.igual(2.0 / 3.0, m.f1(1), "f1 clase 1");
        Check.igual(1.0, m.precision(2), "precision clase 2");
        Check.igual(0.5, m.recall(2), "recall clase 2");
        Check.igual(2.0 / 3.0, m.f1(2), "f1 clase 2");
        Check.igual(2.0 / 3.0, m.macroF1(), "macroF1");

        MatrizConfusion vacia = new MatrizConfusion(2);
        Check.igual(0.0, vacia.precision(0), "precision sin predicciones no divide entre 0");
        Check.igual(0.0, vacia.f1(1), "f1 sin datos no divide entre 0");
    }
}
