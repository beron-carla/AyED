package ListasGenericas.tp01.ejercicio2.estructuras.Ejercicio3;

import ListasGenericas.tp01.ejercicio2.estructuras.ListaEnlazadaGenerica;
import ListasGenericas.tp01.ejercicio2.estructuras.ListaGenerica;

public class ColaGenerica<T> {
    private ListaGenerica<T>datos;

    public ColaGenerica(){
        this.datos = new ListaEnlazadaGenerica<T>();

    }
    /*
    * Agrega elem a la cola.
    * */
    public void encolar(T elem){
        datos.agregarFinal(elem);
    }
    /*
    * Elimina y devuelve el primer elemento de la cola
    * */
    public T desencolar(){
        if(datos.esVacia()){
            return null;
        }
        T elem = datos.elemento(1);
        datos.eliminarEn(1);
        return elem;
    }
    /*
    * Devuelve el elemento en el topo de la cola sin eliminarlo
    * */
    public T tope(){
        if(datos.esVacia()){
            return null;
        }
        return datos.elemento(1);
    }

    /*
    * Retorna true si la cola está vacia, false en caso contrario
    *  */
    public boolean esVacia(){
        return datos.esVacia();
    }

}
