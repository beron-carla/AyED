package tp02;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import tp01.estructuraslistasgenericas.ListaEnlazadaGenerica;
import tp01.estructuraslistasgenericas.ListaGenerica;

import static org.junit.jupiter.api.Assertions.*;

public class TestArbolGeneral {

    @BeforeEach
    void setUp() {

    }

    @Test
    @DisplayName("Un arbol vacio")
    void arbolVacio() {
        ArbolGeneral<String> arbolGeneral = new ArbolGeneral<>(null);
        // assertTrue
        //assertEquals
        assertTrue(arbolGeneral.esVacio());
    }

    @Test
    @DisplayName("Un arbol tiene hijos, el hijo es una hoja")
    void arbolConHijos() {
        ListaGenerica<ArbolGeneral<String>> hijos = new ListaEnlazadaGenerica<ArbolGeneral<String>>();
        hijos.agregarFinal(new ArbolGeneral<>("t1"));
        ArbolGeneral<String> arbolGeneral = new ArbolGeneral<>("raiz");
        arbolGeneral.setHijos(hijos);

        assertTrue(arbolGeneral.tieneHijos());
        assertTrue(arbolGeneral.getHijos().elemento(1).esHoja());

    }

    @Test
    @DisplayName("un arbol tiene hijos, devuelve una lista")
    void testProbandoMetodosDeRetorno() {

        ArbolGeneral<String> arbolGeneral = new ArbolGeneral<>("raiz", new ListaEnlazadaGenerica<ArbolGeneral<String>>());
        ListaGenerica<ArbolGeneral<String>> hijos = new ListaEnlazadaGenerica<ArbolGeneral<String>>();
        hijos.agregarFinal(new ArbolGeneral<>("T1"));
        arbolGeneral.setHijos(hijos);

    }

    @Test
    @DisplayName("se crea un arbol con hijos == null")
    void testConstructorConHijosNull() {
        ArbolGeneral<String> arbolGeneral = new ArbolGeneral<>("raiz", null);

        assertNotNull(arbolGeneral);
        assertEquals("raiz", arbolGeneral.getDato());
        assertNotNull(arbolGeneral.getHijos());
        assertTrue(arbolGeneral.getHijos().esVacia());
        assertFalse(arbolGeneral.tieneHijos());

    }

    @Test
    @DisplayName("testeando getDato")
    void testGetDato() {
        ArbolGeneral<Integer> arbolGeneral = new ArbolGeneral<>(42);

        assertEquals(Integer.valueOf(42), arbolGeneral.getDato());
    }

    @Test
    @DisplayName("testeando setDato")
    void testSetDato() {
        ArbolGeneral<String> arbolGeneral = new ArbolGeneral<>("raiz", null);

        arbolGeneral.setDato("modificado");

        assertEquals("modificado", arbolGeneral.getDato());
    }

    @Test
    @DisplayName("testeando agregar un hijo")
    void testAgregarUnHijo() {
        ArbolGeneral<String> arbolGeneral = new ArbolGeneral<>("padre");
        ArbolGeneral<String> arbolGeneral1 = new ArbolGeneral<>("hijo");

        arbolGeneral.agregarHijo(arbolGeneral1);

        assertTrue(arbolGeneral.tieneHijos());

        assertEquals(1, arbolGeneral.getHijos().tamanio());

        assertEquals("hijo", arbolGeneral.getHijos().elemento(1).getDato());

    }

    @Test
    @DisplayName("testeando eliminar hijos")
    void testEliminarHijos() {
        ArbolGeneral<String> padre = new ArbolGeneral<>("raiz");
        ArbolGeneral<String> hijo = new ArbolGeneral<>("hijo");
        padre.agregarHijo(hijo);
        padre.eliminarHijo(hijo);

        assertEquals(0, padre.getHijos().tamanio());
        assertFalse(padre.tieneHijos());
    }
    
}
