# TAD RepositorioMuestras (especificacion formal)

```
TAD RepositorioMuestras
  Datos:      coleccion dinamica de Muestra
  Invariantes:
    cantidad >= 0
    para toda muestra a, b distintas: a.id != b.id
    cantidad == 0  =>  inicio == null

  insertar(m: Muestra): void
    Pre:  m != null  y  no existe muestra con id = m.id
    Post: existe(m.id)  y  cantidad' = cantidad + 1

  eliminar(id: int): boolean
    Pre:  true
    Post: si existia(id): cantidad' = cantidad - 1, no existe(id) y retorna true
          si no existia:  cantidad' = cantidad y retorna false

  buscar(id: int): Muestra
    Pre:  true
    Post: retorna la muestra con ese id, o null si no existe; el estado no cambia

  cantidad(): int
    Post: retorna cantidad; el estado no cambia

  estaVacio(): boolean
    Post: retorna (cantidad == 0); el estado no cambia

  recorrer(): Muestra[]
    Post: retorna las cantidad muestras en orden de insercion; el estado no cambia
```
