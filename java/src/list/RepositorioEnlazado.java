package list;

import tad.Muestra;
import tad.RepositorioMuestras;

public class RepositorioEnlazado implements RepositorioMuestras {

    private static class Nodo {
        Muestra dato;
        Nodo siguiente;

        Nodo(Muestra dato) {
            this.dato = dato;
        }
    }

    private Nodo inicio;
    private Nodo fin;      // ultimo nodo: permite insertar al final sin recorrer
    private int cantidad;

    @Override
    public void insertar(Muestra m) {
        if (m == null) {
            throw new IllegalArgumentException("La muestra no puede ser null");
        }
        if (buscar(m.getId()) != null) {
            throw new IllegalArgumentException("Ya existe una muestra con id " + m.getId());
        }
        Nodo nuevo = new Nodo(m);
        if (inicio == null) {
            inicio = nuevo;
        } else {
            fin.siguiente = nuevo;
        }
        fin = nuevo;
        cantidad++;
    }

    @Override
    public boolean eliminar(int id) {
        Nodo anterior = null;
        Nodo actual = inicio;
        while (actual != null && actual.dato.getId() != id) {
            anterior = actual;
            actual = actual.siguiente;
        }
        if (actual == null) {
            return false;
        }
        if (anterior == null) {
            inicio = actual.siguiente;        // se elimina el primero
        } else {
            anterior.siguiente = actual.siguiente;
        }
        if (actual == fin) {
            fin = anterior;                   // se elimina el ultimo
        }
        cantidad--;
        return true;
    }

    @Override
    public Muestra buscar(int id) {
        Nodo actual = inicio;
        while (actual != null) {
            if (actual.dato.getId() == id) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    @Override
    public Muestra[] recorrer() {
        Muestra[] resultado = new Muestra[cantidad];
        Nodo actual = inicio;
        int i = 0;
        while (actual != null) {
            resultado[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return resultado;
    }

    @Override
    public int cantidad() {
        return cantidad;
    }

    @Override
    public boolean estaVacio() {
        return cantidad == 0;
    }
}
