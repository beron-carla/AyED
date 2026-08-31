package tp02;

import tp01.estructuraslistasgenericas.ListaEnlazadaGenerica;
import tp01.estructuraslistasgenericas.ListaGenerica;

public class RecorridosAG {

    //Retorna una lista con los elementos impares del árbol "a", que sean mayores
    //al valor "n" pasado por parámetro, recorrido en preorden

    public ListaGenerica<Integer> numerosImparesMayoresQuePreOrden(ArbolGeneral<Integer> a, Integer n) {
        ListaGenerica<Integer> lista = new ListaEnlazadaGenerica<>();
        numerosImparesMayores(a, n, lista);

        return lista;

    }

    private void numerosImparesMayores(ArbolGeneral<Integer> nodo, Integer n, ListaGenerica<Integer> lista) {
        //filtro
        if (nodo.getDato() % 2 != 0 && nodo.getDato() > n) {
            lista.agregarFinal(nodo.getDato());
        }
        //caso base: si es hoja no entra al bucle
        ListaGenerica<ArbolGeneral<Integer>> hijos = nodo.getHijos();
        hijos.comenzar();
        while (!hijos.fin()) {
            ArbolGeneral<Integer> hijo = hijos.proximo();
            numerosImparesMayores(hijo, n, lista);
        }
    }
}
