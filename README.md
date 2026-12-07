# TransformerDS

Proyecto final de Algoritmos y Estructuras de Datos (UTP). Un Transformer clasifica intenciones de un asistente inteligente en español (MASSIVE, es-ES) y las **estructuras de datos propias** organizan el sistema alrededor del modelo.

> **Estado actual:** las estructuras de datos en Java están implementadas y probadas. Falta obtener predicciones reales del modelo, cerrar la integración con datos reales y revisar la documentación.

---

## 1. Avance

### Estructuras de datos (Java)

| Rol | Estructura | Clase | Estado |
|---|---|---|---|
| A | TAD + lista enlazada | `tad/RepositorioMuestras`, `list/RepositorioEnlazado` | Listo |
| B | Cola | `stack_queue/ColaInferencia` | Listo |
| B | Pila | `stack_queue/PilaHistorial` | Listo |
| B | Matriz 2D | `array/MatrizConfusion` | Listo |
| C | Arreglo 1D | `array/ArregloEtiquetas` | Listo |
| C | ABB | `tree/IndiceAbb` | Listo |
| D | AVL | `tree/IndiceAvl` | Listo |

### Pruebas

- Pruebas propias sin dependencias (`Check` + `EjecutarPruebas`), una clase de prueba por estructura.
- Resultado: **628 pruebas pasadas, 0 falladas**.
- Casos límite cubiertos: estructura vacía, ID repetido, `null`, eliminar inicio, medio y final, eliminar inexistente, reutilizar tras vaciar, 1000 a 2000 elementos.
- El AVL se verifica contra la cota de altura `1.44 · log2(n)`, también después de eliminar.

### Integración en `Main`

El flujo de la demo con `data/sample` ya funciona:

1. Se carga cada solicitud en `ColaInferencia` (FIFO).
2. Se procesa en orden y se clasifica con `ClasificadorOffline`.
3. Cada resultado se apila en `PilaHistorial`.
4. Se llena `MatrizConfusion` y se calculan accuracy y macro-F1.
5. Cada predicción se indexa por id en `IndiceAbb` y en `IndiceAvl`.
6. Se exporta `results/java_confusion_matrix.csv`.

Salida de la demo (12 solicitudes de ejemplo):

```text
Solicitudes en cola: 12
Procesadas: 12
Accuracy: 0.8333
Macro F1: 0.8310
ABB: 12 nodos, altura 12
AVL: 12 nodos, altura 4
```

Con ids ascendentes el ABB degenera en una lista (altura n) y el AVL se mantiene balanceado (altura cercana a log2 n). Es el argumento principal para justificar el AVL en la sustentación.

### Documentación

| Archivo | Estado |
|---|---|
| `docs/complejidad.md` | Big O de todas las estructuras |
| `docs/arquitectura.md` | Flujo del pipeline actualizado |
| `docs/tad_informal.md`, `docs/tad_formal.md` | Existen; falta revisarlos en grupo contra el código |

---

## 2. Pendiente

### Prioridad alta

- [ ] **Obtener predicciones reales.** Hoy solo se usa `data/sample/predictions_test.tsv` (12 ejemplos), así que el modelo no tiene resultados reales. Decidir entre:
  - el Python del repo (`prepare_dataset.py`, `train.py`, `evaluate.py`), o
  - el motor Java `transformer-ds.jar`, adaptando `ClasificadorOffline` a su `predicciones.csv`.
- [ ] **Confirmar con el docente** qué opción es aceptada, porque la consigna menciona PyTorch y Hugging Face.
- [ ] **Commits individuales.** Cada integrante sube su parte con commits propios, pequeños y descriptivos.

### Integración

- [ ] Usar `RepositorioEnlazado` para cargar `train.tsv` y reportar el tamaño de cada split.
- [ ] Comparar la matriz de Java con `results/confusion_matrix.csv` generada por scikit-learn (si se usa Python).
- [ ] Opcional: reemplazar `ClasificadorOffline` por un clasificador que invoque el modelo en vivo.
- [ ] Opcional: función de música como extra, aprovechando la cola (lista de reproducción) y la pila (historial).

### Documentación y entrega

- [ ] Revisar que el TAD informal y formal coincidan con la implementación (operaciones, precondiciones, postcondiciones, invariantes).
- [ ] Completar el diagrama de arquitectura.
- [ ] Preparar la sustentación: cada integrante explica su clase sin mirar y puede modificarla en vivo.

### Orden sugerido

1. Decidir la fuente de predicciones y hablar con el docente.
2. Subir todo a Git con commits repartidos.
3. Generar o conseguir las predicciones reales y correr Java con ellas.
4. Integrar la carga de `train.tsv` y comparar matrices.
5. Revisar documentos y ensayar la defensa.

---

## 3. Estructura del repositorio

```text
docs/       tad_informal, tad_formal, arquitectura, complejidad
data/       sample/ (datos de ejemplo), processed/ (los genera prepare_dataset.py)
java/src/   tad, list, stack_queue, tree, array, app
java/test/  pruebas sin dependencias (Check + EjecutarPruebas)
python/     config, prepare_dataset, train, evaluate
results/    metrics.json, confusion_matrix.csv, predictions_test.tsv
```

## 4. Cómo ejecutar

### Java (JDK 11 o superior)

```text
java/run.sh test        # pruebas  (Windows: java\run.bat test)
java/run.sh             # demo con data/sample (Windows: java\run.bat)
```

Con datos reales:

```text
java/run.sh data/processed/labels.txt results/predictions_test.tsv
```

### NetBeans

1. File > New Project > **Java with Existing Sources**.
2. Carpeta del proyecto: la raíz `transformer-ds`.
3. Source Package Folders: `java/src`. Test Package Folders: `java/test`.
4. Properties > Run: Main Class `app.Main` y Working Directory en la raíz `transformer-ds`.
5. Para las pruebas, abrir `EjecutarPruebas.java` y pulsar Shift+F6.

### Python

```text
pip install -r python/requirements.txt
python python/prepare_dataset.py
python python/train.py
python python/evaluate.py
```

Se ejecutan desde la raíz del repositorio. Se recomienda GPU (Google Colab sirve). **Todavía no se ha ejecutado en este proyecto.**

## 5. Contrato entre Python y Java

`results/predictions_test.tsv`, separado por tabuladores, con encabezado:

```text
id	texto	real	pred	score
```

`real` y `pred` son índices según el orden de `data/processed/labels.txt`. Java lee ese archivo, encola cada solicitud en `ColaInferencia`, procesa en orden FIFO, apila cada resultado en `PilaHistorial` y llena `MatrizConfusion`. Su matriz debe coincidir con `results/confusion_matrix.csv` generada por scikit-learn.

## 6. Convención de commits

`feat(area): ...`, `fix(area): ...`, `test(area): ...`, `docs(area): ...`. Un commit, un cambio.

Áreas: `tad`, `list`, `queue`, `stack`, `matrix`, `abb`, `avl`, `dataset`, `model`.

Ejemplos: `feat(avl): implementa rotaciones`, `test(list): agrega caso de lista vacia`.

Importante: el conjunto `test` nunca se usa en entrenamiento ni para elegir hiperparámetros.
