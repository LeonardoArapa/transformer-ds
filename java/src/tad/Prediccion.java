package tad;

public class Prediccion {
    private final int id;
    private final String texto;
    private final int etiquetaReal;
    private final int etiquetaPredicha;
    private final double score;

    public Prediccion(int id, String texto, int etiquetaReal, int etiquetaPredicha, double score) {
        this.id = id;
        this.texto = texto;
        this.etiquetaReal = etiquetaReal;
        this.etiquetaPredicha = etiquetaPredicha;
        this.score = score;
    }

    public int getId() { return id; }
    public String getTexto() { return texto; }
    public int getEtiquetaReal() { return etiquetaReal; }
    public int getEtiquetaPredicha() { return etiquetaPredicha; }
    public double getScore() { return score; }
    public boolean esAcierto() { return etiquetaReal == etiquetaPredicha; }

    @Override
    public String toString() {
        return "Prediccion{id=" + id + ", real=" + etiquetaReal + ", pred=" + etiquetaPredicha
                + ", score=" + String.format("%.2f", score) + "}";
    }
}
