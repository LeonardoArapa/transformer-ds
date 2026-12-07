import tad.Prediccion;
import tree.IndiceAvl;

public class TestIndiceAvl {
    private static Prediccion p(int id) {
        return new Prediccion(id, "texto " + id, 0, 0, 0.9);
    }

    private static boolean ordenado(Prediccion[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].getId() >= a[i].getId()) {
                return false;
            }
        }
        return true;
    }

    private static IndiceAvl con(int... ids) {
        IndiceAvl avl = new IndiceAvl();
        for (int id : ids) {
            avl.insertar(p(id));
        }
        return avl;
    }

    public static void ejecutar() {
        System.out.println("TestIndiceAvl");

        IndiceAvl vacio = new IndiceAvl();
        Check.igual(0, vacio.altura(), "altura de arbol vacio");
        Check.verdadero(vacio.buscar(1) == null, "buscar en vacio");
        Check.verdadero(!vacio.eliminar(1), "eliminar en vacio");

        // Rotaciones: con 3 nodos el arbol balanceado tiene altura 2
        Check.igual(2, con(30, 20, 10).altura(), "rotacion LL");
        Check.igual(2, con(10, 20, 30).altura(), "rotacion RR");
        Check.igual(2, con(30, 10, 20).altura(), "rotacion LR");
        Check.igual(2, con(10, 30, 20).altura(), "rotacion RL");
        Check.verdadero(ordenado(con(30, 10, 20).recorridoInorden()), "inorden correcto tras LR");

        IndiceAvl avl = new IndiceAvl();
        Check.lanza(IllegalArgumentException.class, () -> avl.insertar(null), "insertar null");
        avl.insertar(p(1));
        Check.lanza(IllegalArgumentException.class, () -> avl.insertar(p(1)), "insertar id repetido");

        // Ids ascendentes: el peor caso del ABB
        IndiceAvl grande = new IndiceAvl();
        int n = 1000;
        for (int i = 1; i <= n; i++) {
            grande.insertar(p(i));
        }
        double limite = 1.44 * Math.log(n) / Math.log(2);
        Check.igual(n, grande.cantidad(), "cantidad tras 1000 inserciones");
        Check.verdadero(grande.altura() <= limite, "altura " + grande.altura() + " <= " + limite);
        Check.verdadero(grande.buscar(777) != null && grande.buscar(5000) == null, "buscar en arbol grande");
        Check.verdadero(ordenado(grande.recorridoInorden()), "inorden ordenado");

        // Eliminar y rebalancear
        for (int i = 1; i <= n; i += 2) {
            Check.verdadero(grande.eliminar(i), "eliminar " + i);
        }
        Check.igual(500, grande.cantidad(), "cantidad tras eliminar impares");
        Check.verdadero(grande.altura() <= 1.44 * Math.log(500) / Math.log(2), "sigue balanceado tras eliminar");
        Check.verdadero(ordenado(grande.recorridoInorden()), "inorden ordenado tras eliminar");
        Check.verdadero(!grande.eliminar(1), "eliminar inexistente devuelve false");
        Check.igual(grande.cantidad(), grande.recorridoInorden().length, "cantidad coincide con inorden");
    }
}
