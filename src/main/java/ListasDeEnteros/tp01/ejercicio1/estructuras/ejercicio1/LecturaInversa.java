package ListasDeEnteros.tp01.ejercicio1.estructuras.ejercicios;

import ListasDeEnteros.tp01.ejercicio1.estructuras.ListaDeEnteros;

public class LecturaInversa {

    public static void imprimirInverso(ListaDeEnteros lista){
        imprimirInversoRecursivo(lista,1);
    }
    private static void imprimirInversoRecursivo(ListaDeEnteros lista, int pos){
        if (pos > lista.tamanio()){
            return;
        }
        imprimirInversoRecursivo(lista, pos + 1);
        System.out.println(lista.elemento(pos));
    }

}
