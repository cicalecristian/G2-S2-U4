package es2;

import java.util.List;

public class Main implements Functions {
    static void main(String[] args) {
        int number = 5;

        List<Integer> numero = Functions.numeriCasuali(number);
        System.out.println("numeri casuali ordinati: " + numero);

        List<Integer> listaInversa = Functions.numeriInversi(numero);
        System.out.println("con numeri inversi: " + listaInversa);

        List<Integer> lista = List.of(10, 20, 30, 40, 50, 60);

        Functions.numeriPariDispari(lista, true);
        Functions.numeriPariDispari(lista, false);
    }
}
