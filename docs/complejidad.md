# Complejidad (Big O)

n = elementos almacenados, k = numero de clases.

## ColaInferencia (lista enlazada con frente y fondo)
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| encolar | O(1) | O(1) |
| desencolar | O(1) | O(1) |
| verFrente | O(1) | O(1) |
| tamano, estaVacia | O(1) | O(1) |
| vaciar | O(1) | O(1) |

Se mantiene un puntero al fondo; sin el, encolar seria O(n).

## PilaHistorial (lista enlazada con tope)
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| apilar | O(1) | O(1) |
| desapilar | O(1) | O(1) |
| verTope | O(1) | O(1) |
| ultimas(k) | O(min(k, n)) | O(min(k, n)) |
| tamano, estaVacia, vaciar | O(1) | O(1) |

## MatrizConfusion (int[k][k])
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| registrar, obtener | O(1) | O(1) |
| aciertos, accuracy | O(k) | O(1) |
| soporte, predichos, precision, recall, f1 | O(k) | O(1) |
| macroF1 | O(k^2) | O(1) |
| exportarCsv, aTexto | O(k^2) | O(1) |

Espacio total de la estructura: O(k^2).

## RepositorioEnlazado (lista enlazada simple con inicio y fin)
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| insertar | O(n) por verificar id unico; el enlace al final es O(1) | O(1) |
| eliminar | O(n) | O(1) |
| buscar | O(n) | O(1) |
| recorrer | O(n) | O(n) por el arreglo devuelto |
| cantidad, estaVacio | O(1) | O(1) |

Se mantiene un puntero al fin: sin el, enlazar al final tambien seria O(n).

## ArregloEtiquetas
| Operacion | Tiempo | Espacio extra |
|---|---|---|
| obtener, tamano | O(1) | O(1) |
| indiceDe | O(k) por busqueda lineal | O(1) |

## IndiceAbb (arbol binario de busqueda por id)
| Operacion | Promedio | Peor caso |
|---|---|---|
| insertar, buscar, eliminar | O(log n) | O(n) con ids ascendentes (el arbol degenera en lista) |
| recorridoInorden | O(n) | O(n) |
| altura | O(n) | O(n) |

## IndiceAvl (ABB autobalanceado)
| Operacion | Tiempo |
|---|---|
| insertar, buscar, eliminar | O(log n) garantizado: altura <= 1.44 * log2(n) |
| recorridoInorden | O(n) |
| altura, cantidad | O(1) (la altura se guarda en la raiz) |

Cada insercion o eliminacion hace como maximo O(log n) actualizaciones de altura y rotaciones. Con ids ascendentes, el ABB llega a altura n y el AVL se queda cerca de log2(n).
