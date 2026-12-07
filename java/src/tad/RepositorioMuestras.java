package tad;

public interface RepositorioMuestras {
    void insertar(Muestra m);
    boolean eliminar(int id);
    Muestra buscar(int id);
    int cantidad();
    boolean estaVacio();
    Muestra[] recorrer();
}
