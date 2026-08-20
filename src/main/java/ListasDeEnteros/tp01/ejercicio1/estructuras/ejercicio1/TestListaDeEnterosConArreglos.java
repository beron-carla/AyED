package ListasDeEnteros.tp01.ejercicio1.estructuras.ejercicio1;

import ListasDeEnteros.tp01.ejercicio1.estructuras.ListaDeEnterosConArreglos;

public class TestListaDeEnterosConArreglos {
    public static void main(String[] args) {

        //EJERCICIO 1.2
        var listaDeEnterosConArreglos = new ListaDeEnterosConArreglos();

        for (int i= 0; i < args.length ; i++ ){
            listaDeEnterosConArreglos.agregarFinal(Integer.parseInt(args[i]));
        }


        listaDeEnterosConArreglos.comenzar();

        while(!listaDeEnterosConArreglos.fin()){
            System.out.println(listaDeEnterosConArreglos.proximo());
        }

        //Ejercicio 1.5 recursividad
        //Imprime los elementos de una lista en sentido inverso
        LecturaInversa.imprimirInverso(listaDeEnterosConArreglos);







    }
}
