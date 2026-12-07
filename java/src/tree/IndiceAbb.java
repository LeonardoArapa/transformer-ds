package tree;

import tad.Prediccion;

public class IndiceAbb {

    private static class Nodo {
        int clave;
        Prediccion valor;
        Nodo izq;
        Nodo der;

        Nodo(int clave, Prediccion valor) {
            this.clave = clave;
            this.valor = valor;
        }
    }

    private Nodo raiz;
    private int cantidad;

    public void insertar(Prediccion p) {
        if (p == null) {
            throw new IllegalArgumentException("La prediccion no puede ser null");
        }
        int clave = p.getId();
        if (raiz == null) {
            raiz = new Nodo(clave, p);
            cantidad++;
            return;
        }
        Nodo actual = raiz;
        while (true) {
            if (clave == actual.clave) {
                throw new IllegalArgumentException("Ya existe una prediccion con id " + clave);
            }
            if (clave < actual.clave) {
                if (actual.izq == null) {
                    actual.izq = new Nodo(clave, p);
                    break;
                }
                actual = actual.izq;
            } else {
                if (actual.der == null) {
                    actual.der = new Nodo(clave, p);
                    break;
                }
                actual = actual.der;
            }
        }
        cantidad++;
    }

    public Prediccion buscar(int id) {
        Nodo actual = raiz;
        while (actual != null) {
            if (id == actual.clave) {
                return actual.valor;
            }
            actual = id < actual.clave ? actual.izq : actual.der;
        }
        return null;
    }

    public boolean eliminar(int id) {
        int antes = cantidad;
        raiz = eliminar(raiz, id);
        return cantidad < antes;
    }

    private Nodo eliminar(Nodo nodo, int id) {
        if (nodo == null) {
            return null;
        }
        if (id < nodo.clave) {
            nodo.izq = eliminar(nodo.izq, id);
        } else if (id > nodo.clave) {
            nodo.der = eliminar(nodo.der, id);
        } else {
            if (nodo.izq == null) {            // hoja o solo hijo derecho
                cantidad--;
                return nodo.der;
            }
            if (nodo.der == null) {            // solo hijo izquierdo
                cantidad--;
                return nodo.izq;
            }
            Nodo sucesor = nodo.der;           // dos hijos: menor del subarbol derecho
            while (sucesor.izq != null) {
                sucesor = sucesor.izq;
            }
            nodo.clave = sucesor.clave;
            nodo.valor = sucesor.valor;
            nodo.der = eliminar(nodo.der, sucesor.clave);
        }
        return nodo;
    }

    public Prediccion[] recorridoInorden() {
        Prediccion[] resultado = new Prediccion[cantidad];
        llenar(raiz, resultado, new int[] {0});
        return resultado;
    }

    private void llenar(Nodo nodo, Prediccion[] destino, int[] posicion) {
        if (nodo == null) {
            return;
        }
        llenar(nodo.izq, destino, posicion);
        destino[posicion[0]++] = nodo.valor;
        llenar(nodo.der, destino, posicion);
    }

    public int altura() {
        return altura(raiz);
    }

    private int altura(Nodo nodo) {
        if (nodo == null) {
            return 0;
        }
        return 1 + Math.max(altura(nodo.izq), altura(nodo.der));
    }

    public int cantidad() {
        return cantidad;
    }
}
