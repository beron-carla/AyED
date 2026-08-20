package ListasGenericas.tp01.ejercicio2.estructuras.ejercicio3.ejercicio4;

public class Main {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("TestBalanceo - Ingrese datos");
            return;
        }

        String s = args[0];
        if (TestBalanceo.estaBalanceado(s)) {
            System.out.println(s + " esta balanceado");
        } else {
            System.out.println(s + " no está balanceado");
        }

    }
}
