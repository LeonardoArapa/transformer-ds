# TAD RepositorioMuestras (especificacion informal)

## Proposito
Almacenar y administrar de forma dinamica las muestras (texto y etiqueta) del dataset antes del preprocesamiento, sin limite fijo de tamano.

## Datos
Coleccion dinamica de `Muestra`. Cada muestra tiene `id` unico, `texto` y `etiqueta`.

## Operaciones
- `insertar(m)`: agrega una muestra nueva al repositorio.
- `eliminar(id)`: quita la muestra con ese id; indica si existia.
- `buscar(id)`: devuelve la muestra con ese id o `null` si no existe.
- `cantidad()`: numero de muestras almacenadas.
- `estaVacio()`: indica si no hay muestras.
- `recorrer()`: devuelve todas las muestras en orden de insercion.

## Invariantes
- `cantidad >= 0`.
- Los ids son unicos.
- Si `cantidad == 0`, el inicio de la estructura es `null`.
