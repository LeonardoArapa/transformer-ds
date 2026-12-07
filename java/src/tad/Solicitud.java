package tad;

public class Solicitud {
    private final int id;
    private final String texto;
    private final int etiquetaReal;

    public Solicitud(int id, String texto, int etiquetaReal) {
        this.id = id;
        this.texto = texto;
        this.etiquetaReal = etiquetaReal;
    }

    public int getId() { return id; }
    public String getTexto() { return texto; }
    public int getEtiquetaReal() { return etiquetaReal; }

    @Override
    public String toString() {
        return "Solicitud{id=" + id + ", texto='" + texto + "'}";
    }
}
