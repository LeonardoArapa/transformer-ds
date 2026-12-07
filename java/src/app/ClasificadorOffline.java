package app;

import stack_queue.ColaInferencia;
import tad.Prediccion;
import tad.Solicitud;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ClasificadorOffline implements Clasificador {

    private final Prediccion[] resultados;
    private int siguiente;

    private ClasificadorOffline(Prediccion[] resultados) {
        this.resultados = resultados;
    }

    public static ClasificadorOffline cargar(String ruta, ColaInferencia cola) throws IOException {
        int n = 0;
        try (BufferedReader in = Files.newBufferedReader(Paths.get(ruta))) {
            in.readLine();
            while (in.readLine() != null) {
                n++;
            }
        }
        Prediccion[] resultados = new Prediccion[n];
        try (BufferedReader in = Files.newBufferedReader(Paths.get(ruta))) {
            in.readLine();
            String linea;
            int i = 0;
            while ((linea = in.readLine()) != null) {
                String[] c = linea.split("\t");
                int id = Integer.parseInt(c[0]);
                String texto = c[1];
                int real = Integer.parseInt(c[2]);
                int pred = Integer.parseInt(c[3]);
                double score = Double.parseDouble(c[4]);
                resultados[i++] = new Prediccion(id, texto, real, pred, score);
                cola.encolar(new Solicitud(id, texto, real));
            }
        }
        return new ClasificadorOffline(resultados);
    }

    @Override
    public Prediccion clasificar(Solicitud s) {
        Prediccion p = resultados[siguiente++];
        if (p.getId() != s.getId()) {
            throw new IllegalStateException("Orden FIFO roto: se esperaba id " + p.getId()
                    + " y llego " + s.getId());
        }
        return p;
    }
}
