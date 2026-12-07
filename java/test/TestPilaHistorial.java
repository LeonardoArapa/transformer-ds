import stack_queue.PilaHistorial;
import tad.Prediccion;

public class TestPilaHistorial {
    private static Prediccion p(int id) {
        return new Prediccion(id, "texto " + id, 0, 0, 0.9);
    }

    public static void ejecutar() {
        System.out.println("TestPilaHistorial");

        PilaHistorial pila = new PilaHistorial();
        Check.verdadero(pila.estaVacia(), "pila nueva esta vacia");
        Check.lanza(IllegalStateException.class, pila::desapilar, "desapilar en pila vacia");
        Check.lanza(IllegalStateException.class, pila::verTope, "verTope en pila vacia");
        Check.lanza(IllegalArgumentException.class, () -> pila.apilar(null), "apilar null");

        pila.apilar(p(1));
        pila.apilar(p(2));
        pila.apilar(p(3));
        Check.igual(3, pila.tamano(), "tamano tras 3 apilar");
        Check.igual(3, pila.verTope().getId(), "verTope es el ultimo");
        Check.igual(3, pila.tamano(), "verTope no elimina");

        Prediccion[] ult = pila.ultimas(2);
        Check.igual(2, ult.length, "ultimas(2) longitud");
        Check.igual(3, ult[0].getId(), "ultimas: la mas reciente primero");
        Check.igual(2, ult[1].getId(), "ultimas: segunda mas reciente");
        Check.igual(3, pila.ultimas(10).length, "ultimas(k > tamano) devuelve todas");
        Check.igual(0, pila.ultimas(0).length, "ultimas(0)");
        Check.lanza(IllegalArgumentException.class, () -> pila.ultimas(-1), "ultimas negativo");

        Check.igual(3, pila.desapilar().getId(), "LIFO primero");
        Check.igual(2, pila.desapilar().getId(), "LIFO segundo");
        Check.igual(1, pila.desapilar().getId(), "LIFO tercero");
        Check.verdadero(pila.estaVacia(), "pila vacia tras desapilar todo");

        pila.apilar(p(9));
        pila.vaciar();
        Check.verdadero(pila.estaVacia(), "vaciar");
    }
}
