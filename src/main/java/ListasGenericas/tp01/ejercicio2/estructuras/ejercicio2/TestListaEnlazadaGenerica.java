package ListasGenericas.tp01.ejercicio2.estructuras.ejercicios;

import ListasGenericas.tp01.ejercicio2.estructuras.ListaEnlazadaGenerica;

import java.util.ArrayList;
import java.util.Map;

public class TestListaEnlazadaGenerica {
    public static void main(String[] args) {
        //Ejercicio 2.3
        var estudiante1= new Estudiante("Perez", "Maria", "ABC123");

        var estudiante2= new Estudiante("Suarez", "Jose", "ABC124");

        var estudiante3= new Estudiante("Tevez", "Pedro", "ABC125");

        var estudiante4= new Estudiante("Galvez", "Marcela", "ABC126");

        Estudiante[]estudiantes = new Estudiante[4];
        estudiantes[0] = estudiante1;
        estudiantes[1] = estudiante2;
        estudiantes[2] = estudiante3;
        estudiantes[3] = estudiante4;

        var listaEnlazadaGenerica = new ListaEnlazadaGenerica<Estudiante>();

        //usando el métedo creado en el punto 2.4.d
        listaEnlazadaGenerica.agregar(estudiantes);

        //ejercicio 2.3
//        listaEnlazadaGenerica.comenzar();
//        listaEnlazadaGenerica.agregarFinal(estudiante1);
//        listaEnlazadaGenerica.agregarFinal(estudiante2);
//        listaEnlazadaGenerica.agregarFinal(estudiante3);
//        listaEnlazadaGenerica.agregarFinal(estudiante4);

        listaEnlazadaGenerica.comenzar();
        while(!listaEnlazadaGenerica.fin()){
            System.out.println(listaEnlazadaGenerica.proximo().tusDatos());
        }


    }
}
