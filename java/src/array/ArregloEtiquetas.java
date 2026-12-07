package array;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ArregloEtiquetas {

    private final String[] etiquetas;

    public ArregloEtiquetas(String[] etiquetas) {
        this.etiquetas = new String[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            this.etiquetas[i] = etiquetas[i];
        }
    }

    public static ArregloEtiquetas desdeArchivo(String ruta) throws IOException {
        int n = 0;
        try (BufferedReader in = Files.newBufferedReader(Paths.get(ruta))) {
            String linea;
            while ((linea = in.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    n++;
                }
            }
        }
        String[] datos = new String[n];
        try (BufferedReader in = Files.newBufferedReader(Paths.get(ruta))) {
            String linea;
            int i = 0;
            while ((linea = in.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    datos[i++] = linea.trim();
                }
            }
        }
        return new ArregloEtiquetas(datos);
    }

    public int tamano() {
        return etiquetas.length;
    }

    public String obtener(int indice) {
        if (indice < 0 || indice >= etiquetas.length) {
            throw new IllegalArgumentException("Indice fuera de rango: " + indice);
        }
        return etiquetas[indice];
    }

    public int indiceDe(String nombre) {
        for (int i = 0; i < etiquetas.length; i++) {
            if (etiquetas[i].equals(nombre)) {
                return i;
            }
        }
        return -1;
    }

    public String[] comoArreglo() {
        String[] copia = new String[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            copia[i] = etiquetas[i];
        }
        return copia;
    }
}
