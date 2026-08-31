package tp01.ejercicio1;

import tp01.estructuraslistasdeenteros.ListaDeEnterosEnlazada;

public class TestListaDeEnterosEnlazadas {
    public static void main(String[] args) {
        //Ejercicio 1.3

        ListaDeEnterosEnlazada listaDeEnterosEnlazada = new ListaDeEnterosEnlazada();

        listaDeEnterosEnlazada.comenzar();

        for (int i = 0; i < args.length; i++) {
            listaDeEnterosEnlazada.agregarFinal(Integer.parseInt(args[i]));
        }

        listaDeEnterosEnlazada.comenzar();
        while (!listaDeEnterosEnlazada.fin()) {
            System.out.println(listaDeEnterosEnlazada.proximo());
        }
        //1.5 Metodo recursivo
        LecturaInversa.imprimirInverso(listaDeEnterosEnlazada);


    }
}
