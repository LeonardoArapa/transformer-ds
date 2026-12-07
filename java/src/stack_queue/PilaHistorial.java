package stack_queue;

import tad.Prediccion;

public class PilaHistorial {

    private static class Nodo {
        final Prediccion dato;
        final Nodo abajo;

        Nodo(Prediccion dato, Nodo abajo) {
            this.dato = dato;
            this.abajo = abajo;
        }
    }

    private Nodo tope;
    private int tamano;

    public void apilar(Prediccion p) {
        if (p == null) {
            throw new IllegalArgumentException("La prediccion no puede ser null");
        }
        tope = new Nodo(p, tope);
        tamano++;
    }

    public Prediccion desapilar() {
        if (tope == null) {
            throw new IllegalStateException("El historial esta vacio");
        }
        Prediccion p = tope.dato;
        tope = tope.abajo;
        tamano--;
        return p;
    }

    public Prediccion verTope() {
        if (tope == null) {
            throw new IllegalStateException("El historial esta vacio");
        }
        return tope.dato;
    }

    public Prediccion[] ultimas(int k) {
        if (k < 0) {
            throw new IllegalArgumentException("k no puede ser negativo");
        }
        int n = Math.min(k, tamano);
        Prediccion[] resultado = new Prediccion[n];
        Nodo actual = tope;
        for (int i = 0; i < n; i++) {
            resultado[i] = actual.dato;
            actual = actual.abajo;
        }
        return resultado;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public int tamano() {
        return tamano;
    }

    public void vaciar() {
        tope = null;
        tamano = 0;
    }
}
