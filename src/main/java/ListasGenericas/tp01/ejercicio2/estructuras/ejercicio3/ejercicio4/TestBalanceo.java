package ListasGenericas.tp01.ejercicio2.estructuras.ejercicio3.ejercicio4;

import ListasGenericas.tp01.ejercicio2.estructuras.ejercicio3.PilaGenerica;

public class TestBalanceo {
    public static boolean estaBalanceado(String s) {

        PilaGenerica<Character> pila = new PilaGenerica<Character>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                pila.apilar(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pila.esVacia()) {
                    return false;
                }
                char tope = pila.desapilar();
                if (c == ')' && tope != '(') return false;
                if (c == ']' && tope != '[') return false;
                if (c == '}' && tope != '{') return false;
            }


        }
        return pila.esVacia();
    }

}
