package tad;

public class Muestra {
    private final int id;
    private final String texto;
    private final int etiqueta;

    public Muestra(int id, String texto, int etiqueta) {
        this.id = id;
        this.texto = texto;
        this.etiqueta = etiqueta;
    }

    public int getId() { return id; }
    public String getTexto() { return texto; }
    public int getEtiqueta() { return etiqueta; }

    @Override
    public String toString() {
        return "Muestra{id=" + id + ", etiqueta=" + etiqueta + ", texto='" + texto + "'}";
    }
}
