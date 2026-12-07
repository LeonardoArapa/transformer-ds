package tree;

import tad.Prediccion;

public class IndiceAvl {

    private static class Nodo {
        int clave;
        Prediccion valor;
        Nodo izq;
        Nodo der;
        int altura = 1;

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
        raiz = insertar(raiz, p);
    }

    private Nodo insertar(Nodo nodo, Prediccion p) {
        if (nodo == null) {
            cantidad++;
            return new Nodo(p.getId(), p);
        }
        if (p.getId() < nodo.clave) {
            nodo.izq = insertar(nodo.izq, p);
        } else if (p.getId() > nodo.clave) {
            nodo.der = insertar(nodo.der, p);
        } else {
            throw new IllegalArgumentException("Ya existe una prediccion con id " + p.getId());
        }
        return rebalancear(nodo);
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
            if (nodo.izq == null) {
                cantidad--;
                return nodo.der;
            }
            if (nodo.der == null) {
                cantidad--;
                return nodo.izq;
            }
            Nodo sucesor = nodo.der;
            while (sucesor.izq != null) {
                sucesor = sucesor.izq;
            }
            nodo.clave = sucesor.clave;
            nodo.valor = sucesor.valor;
            nodo.der = eliminar(nodo.der, sucesor.clave);
        }
        return rebalancear(nodo);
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
        return raiz == null ? 0 : raiz.altura;
    }

    public int cantidad() {
        return cantidad;
    }

    // ---- balanceo ----

    private int alturaDe(Nodo nodo) {
        return nodo == null ? 0 : nodo.altura;
    }

    private void actualizarAltura(Nodo nodo) {
        nodo.altura = 1 + Math.max(alturaDe(nodo.izq), alturaDe(nodo.der));
    }

    private int factorBalance(Nodo nodo) {
        return alturaDe(nodo.izq) - alturaDe(nodo.der);
    }

    private Nodo rebalancear(Nodo nodo) {
        actualizarAltura(nodo);
        int factor = factorBalance(nodo);
        if (factor > 1) {                                   // pesado a la izquierda
            if (factorBalance(nodo.izq) < 0) {
                nodo.izq = rotarIzquierda(nodo.izq);        // caso LR
            }
            return rotarDerecha(nodo);                      // caso LL
        }
        if (factor < -1) {                                  // pesado a la derecha
            if (factorBalance(nodo.der) > 0) {
                nodo.der = rotarDerecha(nodo.der);          // caso RL
            }
            return rotarIzquierda(nodo);                    // caso RR
        }
        return nodo;
    }

    private Nodo rotarDerecha(Nodo y) {
        Nodo x = y.izq;
        y.izq = x.der;
        x.der = y;
        actualizarAltura(y);
        actualizarAltura(x);
        return x;
    }

    private Nodo rotarIzquierda(Nodo x) {
        Nodo y = x.der;
        x.der = y.izq;
        y.izq = x;
        actualizarAltura(x);
        actualizarAltura(y);
        return y;
    }
}
