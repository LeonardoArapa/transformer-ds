package app;

import tad.Prediccion;
import tad.Solicitud;

public interface Clasificador {
    Prediccion clasificar(Solicitud s);
}
