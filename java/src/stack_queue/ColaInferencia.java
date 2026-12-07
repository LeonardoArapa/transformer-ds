package stack_queue;

import tad.Solicitud;

public class ColaInferencia {

    private static class Nodo {
        final Solicitud dato;
        Nodo siguiente;

        Nodo(Solicitud dato) {
            this.dato = dato;
        }
    }

    private Nodo frente;
    private Nodo fondo;
    private int tamano;

    public void encolar(Solicitud s) {
        if (s == null) {
            throw new IllegalArgumentException("La solicitud no puede ser null");
        }
        Nodo nuevo = new Nodo(s);
        if (fondo == null) {
            frente = nuevo;
        } else {
            fondo.siguiente = nuevo;
        }
        fondo = nuevo;
        tamano++;
    }

    public Solicitud desencolar() {
        if (frente == null) {
            throw new IllegalStateException("La cola de inferencia esta vacia");
        }
        Solicitud s = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            fondo = null;
        }
        tamano--;
        return s;
    }

    public Solicitud verFrente() {
        if (frente == null) {
            throw new IllegalStateException("La cola de inferencia esta vacia");
        }
        return frente.dato;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public int tamano() {
        return tamano;
    }

    public void vaciar() {
        frente = null;
        fondo = null;
        tamano = 0;
    }
}
