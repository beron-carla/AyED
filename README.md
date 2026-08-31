# Algoritmos y Estructuras de Datos

Resolución de Trabajo Práctico N°1

Ejercicio 1.4
Diferencias de implementación entre Lista de Enteros con Arreglos y Lista de Enteros Enlazada:

ListaDeEnterosConArreglos:
Usa un arreglo Integer[30] de tamaño fijo.
Memoria contigua y estática.
Acceso directo por índice. Ejemplo: elemento[pos] es O(1)
Inserción/eliminación requiere desplazar elementos
Cuando se llena el arreglo, no puedo agregar más

ListaDeEnterosEnlazada:
Usa nodos enlazados con referencias al siguiente
Memoria dináminca(cada nodo se alloca por separado)
Sin límites de tamaño
Acceso por posición requiere recorrer
Inserción eliminación solo cambia punteros

Características| ListaDeEnterosConArreglo | ListaDeEnterosEnlazadas
Tamaño Fijo(30)                    Dinámico
Acceso por pos O(1)                        O(n)
Insert/Elimin O(n)                        O(1)*
Memoria Continua Dispersa

O(1)* una vez posicionado en el nodo anterior

-----------------------------------------------------------------------------
1.6)
a) Comportamiento en la superclase abstracta
No se puede dar comportamiento concreto a ningún método porque todos los métodos
de ListaDeEnteros están declarados como abstract.
La clase se define abstract por dos razones:
1 - No se puede instanciar: una lista abstracta no sabe cómo almacenar sus elementos,
solo define qué operaciones se pueden hacer (agregar, eliminar, etc).
2 - Obliga a las subclases a implementar: cada subclase decide la estrategia de
almacenamiento. ListaDeEnterosConArreglos usa un vector de tamaño fijo, mientras
que ListaDeEnterosEnlazada usa nodos conectados por referencias.
Los mismos métodos tienen diferentes implementaciones.
Se podrian agregar métodos concretos en la superclase.

b) Agregar nodos: principio, medio, final
En una lista enlazada, cada inserción tiene un costo diferente según su posición.

- Al principio (O(1)): se crea el nuevo nodo, se apunta al siguiente al nodo que era inicio,
  y se actualiza inicio para que apunte al nuevo. No requiere recorrer nada.

-En el medio (O(n)): primero hay que recorrer la lista desde el inicio hasta
llegar a la posición deseada, recorrer n nodos.
Luego se enlaza: el siguiente del nodo anterior apunta al nuevo, y el siguiente
del nuevo apunta al nodo que estaba después. El mayor costo es el recorrido.

-Al final (O(1) con puntero a fin, O(n) sin él): si se mantiene el puntero al
último nodo, solo se enlaza el nuevo nodo al final y se actualiza fin.
En la implementación ListaDeEnterosEnlazada tiene el campo fin, asi que esta
operación es constante. Sin ese puntero hay que recorrer toda la lista O(n).

c) Indice del primer elemento en el arreglo
Depende de la implementación. No hay una respuesta única.
En Java los arreglos son cerobaseados, el primer elemento siempre está en el
indice 0. Esto es una restricción del lenguaje, no depende de la implementación.
Lo que sí depende de la implementación es como se mapea esa posición intera del arreglo
a la posición lógica que expone la lista al usuario.
En ListaDeEnterosConArreglos, la posición lógica 1 del usuario se corresponde con
datos[0] (indice 0 del arreglo), es decir, se hace un pos -1 para acceder.
Pero otra implementación podría decidir dejar el indice 0 del arreglo vacio y
que la posición lógia 1 del usuario sea datos[1], o cualquier otra convención.
En resumen: el arreglo en Java siempre arranca en 0, pero la forma de usarlo
dentro de la lista es una decisión de diseño de la implementación.

-----------------------------------------------------------------------------
2.1) Si, se pueden resolver los ejercicios anteriores con ListaGenerica.
La única diferencia es que ListaDeEnteros trabaja exclusivamente con Integer,
mientras que ListaGenerica<T> permite cualquier tipo.
----------------------------------------------------------------------------
2.4)
a) Las implementaciones son practicamente idénticas. La única diferencia es el tipo de dato:
ListaDeEnterosEnlazada usa Integer y NodoEntero, mientras que ListaEnlazadaGenérica usa T
y NodoGenerico<T>. La lógica interna es la misma. La genérica agrega reemplazarEn, clonar, toString.

b) Nodo genérico definición:
public class NodoGenerico<T> {
private T dato;
private NodoGenerico<T> siguiente;,
}

Creación de instancia:
NodoGenérico<Estudiante> nodo = new NodoGenerixo<Estudiante>();

c) elemento() devuelve un objeto de tipo T (el tipo con el que se parametrizó la lista).
Si la lista es de Estudiantes, devuelve un Estudiante.

d) Implementación del método agregar(T[]) en la clase.
-------------------------------------------------------------------------------
4.a) Se utiliza una Pila Genérica. 
