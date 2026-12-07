import tad.Prediccion;
import tree.IndiceAbb;

public class TestIndiceAbb {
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

    public static void ejecutar() {
        System.out.println("TestIndiceAbb");

        IndiceAbb abb = new IndiceAbb();
        Check.igual(0, abb.cantidad(), "cantidad inicial");
        Check.igual(0, abb.altura(), "altura de arbol vacio");
        Check.verdadero(abb.buscar(1) == null, "buscar en vacio");
        Check.verdadero(!abb.eliminar(1), "eliminar en vacio");
        Check.igual(0, abb.recorridoInorden().length, "inorden vacio");

        int[] ids = {50, 30, 70, 20, 40, 60, 80, 35, 45};
        for (int id : ids) {
            abb.insertar(p(id));
        }
        Check.igual(9, abb.cantidad(), "cantidad tras insertar 9");
        Check.verdadero(abb.buscar(45) != null && abb.buscar(45).getId() == 45, "buscar existente");
        Check.verdadero(abb.buscar(99) == null, "buscar inexistente");
        Check.lanza(IllegalArgumentException.class, () -> abb.insertar(p(40)), "insertar id repetido");
        Check.lanza(IllegalArgumentException.class, () -> abb.insertar(null), "insertar null");
        Check.verdadero(ordenado(abb.recorridoInorden()), "inorden ordenado por id");

        Check.verdadero(abb.eliminar(20), "eliminar hoja");
        Check.verdadero(abb.buscar(20) == null, "hoja eliminada");
        abb.insertar(p(25));
        Check.verdadero(abb.eliminar(30) && abb.buscar(30) == null, "eliminar nodo con dos hijos");
        Check.verdadero(abb.buscar(25) != null && abb.buscar(35) != null && abb.buscar(40) != null
                && abb.buscar(45) != null, "los demas nodos siguen");
        Check.verdadero(abb.eliminar(40), "eliminar nodo con un hijo");
        Check.verdadero(!abb.eliminar(40), "eliminar dos veces devuelve false");
        Check.verdadero(abb.eliminar(50), "eliminar la raiz");
        Check.verdadero(ordenado(abb.recorridoInorden()), "inorden ordenado tras eliminar");
        Check.igual(abb.cantidad(), abb.recorridoInorden().length, "cantidad coincide con inorden");

        IndiceAbb lineal = new IndiceAbb();
        for (int i = 1; i <= 100; i++) {
            lineal.insertar(p(i));
        }
        Check.igual(100, lineal.altura(), "degeneracion: ids ascendentes dan altura n");
    }
}
