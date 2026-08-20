package ListasGenericas.tp01.ejercicio2.estructuras.ejercicio3;

import ListasGenericas.tp01.ejercicio2.estructuras.ListaEnlazadaGenerica;
import ListasGenericas.tp01.ejercicio2.estructuras.ListaGenerica;



public class PilaGenerica<T> {
    private ListaGenerica<T>datos;
    public PilaGenerica(){
        this.datos = new ListaEnlazadaGenerica<T>();
    }

    /*
    * Agrega elem a la pila.
    * */
    public void apilar(T elem){
        datos.agregarFinal(elem);
    }
    /*
    * Elimina y devuelve el elemento en el tope de la pila
    * */
    public T desapilar(){
        if(datos.esVacia()){
            return null;
        }
        int ultima = datos.tamanio();
        T elem = datos.elemento(ultima);
        datos.eliminarEn(ultima);
        return elem;
    }
    /*
    * Devuelve el elemento en el tope de la pila sin eliminarlo
    * */

    public T tope(){
        if(datos.esVacia()){
            return null;
        }
        return datos.elemento(datos.tamanio());
    }

    /*
    * Retorna true si la pila está vacia, false en caso contrario.
    * */
    public boolean esVacia(){
        return datos.esVacia();
    }
}
