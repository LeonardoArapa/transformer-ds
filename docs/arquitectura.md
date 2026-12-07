# Arquitectura

```
Dataset (MASSIVE es-ES)
   -> prepare_dataset.py -> data/processed/*.tsv
   -> train.py (fine-tuning, usa train y validation)
   -> evaluate.py (usa test) -> results/predictions_test.tsv, metrics.json, confusion_matrix.csv

Java:
predictions_test.tsv -> ColaInferencia -> Clasificador -> Prediccion
                                                       |-> PilaHistorial
                                                       |-> MatrizConfusion
                                                       |-> IndiceAvl e IndiceAbb (indexan por id)
RepositorioEnlazado (TAD) guarda las muestras de train/validation/test
ArregloEtiquetas guarda los nombres de las clases
```

## Paquetes Java
- `tad`: clases de datos (`Muestra`, `Solicitud`, `Prediccion`) y el contrato `RepositorioMuestras`.
- `list`: `RepositorioEnlazado`.
- `stack_queue`: `ColaInferencia`, `PilaHistorial`.
- `array`: `ArregloEtiquetas`, `MatrizConfusion`.
- `tree`: `IndiceAbb`, `IndiceAvl`.
- `app`: `Main`, `Clasificador`, `ClasificadorOffline`.

## Justificacion de uso real
- Cola: las solicitudes llegan una tras otra y se atienden en orden de llegada (FIFO). `ClasificadorOffline` verifica que el orden se conserva.
- Pila: el historial muestra primero lo ultimo que se clasifico (LIFO).
- Matriz: filas = clase real, columnas = clase predicha; de ella salen accuracy, precision, recall y F1.
- Arbol (ABB/AVL): indexa resultados por id de solicitud para buscarlos sin recorrer todo.

## Modelo base
`distilbert-base-multilingual-cased` (configurable en `python/config.py`). Justificar en el informe: tamano pequeno, soporta espanol y se entrena en poco tiempo.
