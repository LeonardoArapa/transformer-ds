import stack_queue.ColaInferencia;
import tad.Solicitud;

public class TestColaInferencia {
    public static void ejecutar() {
        System.out.println("TestColaInferencia");

        ColaInferencia cola = new ColaInferencia();
        Check.verdadero(cola.estaVacia(), "cola nueva esta vacia");
        Check.igual(0, cola.tamano(), "tamano inicial");
        Check.lanza(IllegalStateException.class, cola::desencolar, "desencolar en cola vacia");
        Check.lanza(IllegalStateException.class, cola::verFrente, "verFrente en cola vacia");
        Check.lanza(IllegalArgumentException.class, () -> cola.encolar(null), "encolar null");

        cola.encolar(new Solicitud(1, "pon una alarma", 0));
        cola.encolar(new Solicitud(2, "como esta el clima", 1));
        cola.encolar(new Solicitud(3, "sube el volumen", 2));
        Check.igual(3, cola.tamano(), "tamano tras 3 encolar");
        Check.igual(1, cola.verFrente().getId(), "verFrente no elimina");
        Check.igual(3, cola.tamano(), "tamano tras verFrente");

        Check.igual(1, cola.desencolar().getId(), "FIFO primero");
        Check.igual(2, cola.desencolar().getId(), "FIFO segundo");
        cola.encolar(new Solicitud(4, "apaga la luz", 3));
        Check.igual(3, cola.desencolar().getId(), "FIFO tercero");
        Check.igual(4, cola.desencolar().getId(), "FIFO cuarto");
        Check.verdadero(cola.estaVacia(), "cola vacia tras desencolar todo");

        cola.encolar(new Solicitud(5, "reutilizacion", 0));
        Check.igual(5, cola.verFrente().getId(), "cola reutilizable tras quedar vacia");
        cola.vaciar();
        Check.verdadero(cola.estaVacia(), "vaciar");
    }
}
