# Árbol Binario de Búsqueda (ABB)

Implementación básica de un **Árbol Binario de Búsqueda** de enteros en Java con operaciones de inserción, eliminación y recorridos en profundidad.

## Archivos

- `Nodo.java`: define el nodo del árbol (`valor`, `izquierdo`, `derecho`).
- `ArbolBinario.java`: implementa el árbol binario de búsqueda con los métodos:
  - `insertar(int valor)`
  - `borrar(int valor)`
  - `preorden()`, `inorden()`, `posorden()` (retornan `LinkedList<Integer>`)
  - `imprimir()`
- `PruebaArbol.java`: clase principal con un ejemplo de inserción de nodos, impresión de recorridos y borrado del valor `30`.

## Requisitos

- Java (JDK).

## Cómo ejecutar

```bash
java PruebaArbol.java
```
