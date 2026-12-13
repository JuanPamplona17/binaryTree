public class PruebaArbol {
    public static void main(String[] args) {
        ArbolBinario arbol = new ArbolBinario();

        arbol.insertar(50);
        arbol.insertar(30);
        arbol.insertar(20);
        arbol.insertar(40);
        arbol.insertar(70);
        arbol.insertar(60);
        arbol.insertar(80);

        System.out.println("Árbol original:");
        arbol.imprimir();
        System.out.println();
        System.out.println("Borrando 30:");
        arbol.borrar(30);
        arbol.imprimir();
    }
}
