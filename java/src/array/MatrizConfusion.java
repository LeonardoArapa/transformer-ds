package array;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class MatrizConfusion {

    private final int[][] matriz;
    private final int numClases;
    private int total;

    public MatrizConfusion(int numClases) {
        if (numClases <= 0) {
            throw new IllegalArgumentException("numClases debe ser mayor que 0");
        }
        this.numClases = numClases;
        this.matriz = new int[numClases][numClases];
    }

    public void registrar(int real, int predicho) {
        validar(real);
        validar(predicho);
        matriz[real][predicho]++;
        total++;
    }

    public int obtener(int real, int predicho) {
        validar(real);
        validar(predicho);
        return matriz[real][predicho];
    }

    public int numClases() {
        return numClases;
    }

    public int total() {
        return total;
    }

    public int aciertos() {
        int suma = 0;
        for (int i = 0; i < numClases; i++) {
            suma += matriz[i][i];
        }
        return suma;
    }

    public double accuracy() {
        return total == 0 ? 0.0 : (double) aciertos() / total;
    }

    public int soporte(int clase) {
        validar(clase);
        int suma = 0;
        for (int j = 0; j < numClases; j++) {
            suma += matriz[clase][j];
        }
        return suma;
    }

    public int predichos(int clase) {
        validar(clase);
        int suma = 0;
        for (int i = 0; i < numClases; i++) {
            suma += matriz[i][clase];
        }
        return suma;
    }

    public double precision(int clase) {
        int p = predichos(clase);
        return p == 0 ? 0.0 : (double) matriz[clase][clase] / p;
    }

    public double recall(int clase) {
        int s = soporte(clase);
        return s == 0 ? 0.0 : (double) matriz[clase][clase] / s;
    }

    public double f1(int clase) {
        double p = precision(clase);
        double r = recall(clase);
        return (p + r) == 0 ? 0.0 : 2 * p * r / (p + r);
    }

    public double macroF1() {
        double suma = 0.0;
        for (int c = 0; c < numClases; c++) {
            suma += f1(c);
        }
        return suma / numClases;
    }

    public void exportarCsv(String ruta, String[] etiquetas) throws IOException {
        if (etiquetas.length != numClases) {
            throw new IllegalArgumentException("Se esperaban " + numClases + " etiquetas");
        }
        try (BufferedWriter out = Files.newBufferedWriter(Paths.get(ruta))) {
            out.write("real/pred");
            for (int j = 0; j < numClases; j++) {
                out.write("," + etiquetas[j]);
            }
            out.newLine();
            for (int i = 0; i < numClases; i++) {
                out.write(etiquetas[i]);
                for (int j = 0; j < numClases; j++) {
                    out.write("," + matriz[i][j]);
                }
                out.newLine();
            }
        }
    }

    public String aTexto() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < numClases; i++) {
            for (int j = 0; j < numClases; j++) {
                sb.append(String.format("%5d", matriz[i][j]));
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private void validar(int clase) {
        if (clase < 0 || clase >= numClases) {
            throw new IllegalArgumentException("Clase fuera de rango: " + clase);
        }
    }
}
