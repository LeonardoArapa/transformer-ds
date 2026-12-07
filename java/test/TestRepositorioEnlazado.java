import list.RepositorioEnlazado;
import tad.Muestra;

public class TestRepositorioEnlazado {
    public static void ejecutar() {
        System.out.println("TestRepositorioEnlazado");

        RepositorioEnlazado repo = new RepositorioEnlazado();
        Check.verdadero(repo.estaVacio(), "repositorio nuevo esta vacio");
        Check.igual(0, repo.cantidad(), "cantidad inicial");
        Check.igual(0, repo.recorrer().length, "recorrer vacio");
        Check.verdadero(repo.buscar(1) == null, "buscar en vacio");
        Check.verdadero(!repo.eliminar(1), "eliminar en vacio");

        repo.insertar(new Muestra(1, "pon una alarma", 0));
        Check.igual(1, repo.cantidad(), "cantidad tras primer insertar");
        Check.verdadero(!repo.estaVacio(), "ya no esta vacio");

        Check.lanza(IllegalArgumentException.class,
                () -> repo.insertar(new Muestra(1, "otro texto", 2)), "insertar id repetido");
        Check.lanza(IllegalArgumentException.class, () -> repo.insertar(null), "insertar null");
        Check.igual(1, repo.cantidad(), "cantidad no cambia tras insertar invalido");

        repo.insertar(new Muestra(2, "como esta el clima", 1));
        repo.insertar(new Muestra(3, "sube el volumen", 2));
        repo.insertar(new Muestra(4, "apaga la luz", 3));

        Muestra[] orden = repo.recorrer();
        Check.igual(4, orden.length, "recorrer devuelve 4");
        Check.igual(1, orden[0].getId(), "orden de insercion: primero");
        Check.igual(2, orden[1].getId(), "orden de insercion: segundo");
        Check.igual(4, orden[3].getId(), "orden de insercion: ultimo");

        Check.verdadero(repo.buscar(3) != null && repo.buscar(3).getEtiqueta() == 2, "buscar existente");
        Check.verdadero(repo.buscar(99) == null, "buscar inexistente");

        Check.verdadero(repo.eliminar(2), "eliminar del medio");
        Check.igual(3, repo.cantidad(), "cantidad tras eliminar medio");
        Check.verdadero(repo.buscar(2) == null, "id 2 ya no existe");
        Check.verdadero(repo.eliminar(1), "eliminar el primero");
        Check.verdadero(repo.eliminar(4), "eliminar el ultimo");
        Check.verdadero(!repo.eliminar(99), "eliminar inexistente devuelve false");
        Check.igual(1, repo.cantidad(), "queda una muestra");

        repo.insertar(new Muestra(5, "tras eliminar el ultimo", 0));
        Muestra[] tras = repo.recorrer();
        Check.igual(2, tras.length, "insertar tras eliminar el ultimo (fin actualizado)");
        Check.igual(5, tras[1].getId(), "la nueva muestra queda al final");

        repo.eliminar(3);
        repo.eliminar(5);
        Check.verdadero(repo.estaVacio() && repo.cantidad() == 0, "cantidad == 0 implica estaVacio");
        repo.insertar(new Muestra(9, "reutilizable", 1));
        Check.igual(1, repo.cantidad(), "reutilizable tras quedar vacio");
    }
}
