import java.util.Iterator;
import java.util.LinkedList;

public class ArbolBinario {
    Nodo raiz;

    public ArbolBinario() {
        this.raiz = null;
    }

    // Insertar un elemento en el árbol
    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo nodo, int valor) {
        if (nodo == null) {
            nodo = new Nodo(valor);
            return nodo;
        }

        if (valor < nodo.valor) {
            nodo.izquierdo = insertarRec(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = insertarRec(nodo.derecho, valor);
        }
        return nodo;
    }

    // Recorrido en preorden utilizando una lista
    public LinkedList<Integer> preorden() {
        return preordenRec(raiz, new LinkedList<>());
    }

    private LinkedList<Integer> preordenRec(Nodo nodo, LinkedList<Integer> lista) {
        if (nodo != null) {
            lista.add(nodo.valor);
            preordenRec(nodo.izquierdo, lista);
            preordenRec(nodo.derecho, lista);
        }
        return lista;
    }

    // Recorrido inorden utilizando una lista
    public LinkedList<Integer> inorden() {
        return inordenRec(raiz, new LinkedList<>());
    }

    private LinkedList<Integer> inordenRec(Nodo nodo, LinkedList<Integer> lista) {
        if (nodo != null) {
            inordenRec(nodo.izquierdo, lista);
            lista.add(nodo.valor);
            inordenRec(nodo.derecho, lista);
        }
        return lista;
    }

    // Recorrido posorden utilizando una lista
    public LinkedList<Integer> posorden() {
        return posordenRec(raiz, new LinkedList<>());
    }

    private LinkedList<Integer> posordenRec(Nodo nodo, LinkedList<Integer> lista) {
        if (nodo != null) {
            posordenRec(nodo.izquierdo, lista);
            posordenRec(nodo.derecho, lista);
            lista.add(nodo.valor);
        }
        return lista;
    }

    // Impresión de elementos
    public void imprimir() {
        System.out.print("Preorden: " + preorden());
        System.out.println();
        System.out.print("Inorden: " + inorden());
        System.out.println();
        System.out.print("Posorden: " + posorden());
    }

    // Borrado de elementos
    public void borrar(int valor) {
        raiz = borrarRec(raiz, valor);
    }

    private Nodo borrarRec(Nodo nodo, int valor) {
        if (nodo == null)
            return nodo;

        if (valor < nodo.valor) {
            nodo.izquierdo = borrarRec(nodo.izquierdo, valor);
        } else if (valor > nodo.valor) {
            nodo.derecho = borrarRec(nodo.derecho, valor);
        } else {
            if (nodo.izquierdo == null)
                return nodo.derecho;
            else if (nodo.derecho == null)
                return nodo.izquierdo;

            nodo.valor = encontrarMinimo(nodo.derecho);

            nodo.derecho = borrarRec(nodo.derecho, nodo.valor);
        }
        return nodo;
    }

    private int encontrarMinimo(Nodo nodo) {
        int min = nodo.valor;
        while (nodo.izquierdo != null) {
            min = nodo.izquierdo.valor;
            nodo = nodo.izquierdo;
        }
        return min;
    }
}
