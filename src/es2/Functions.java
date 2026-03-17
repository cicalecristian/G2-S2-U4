package es2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public interface Functions {

    static List<Integer> numeriCasuali(int intero) {
        List<Integer> lista = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < intero; i++) {
            int numero = random.nextInt(100);
            lista.add(numero);
        }

        lista.sort(null);
        return lista;
    }

    static List<Integer> numeriInversi(List<Integer> listaOriginale) {
        List<Integer> listaNuova = new ArrayList<>(listaOriginale);

        List<Integer> inversa = new ArrayList<>(listaOriginale);
        Collections.reverse(inversa);

        listaNuova.addAll(inversa);
        return listaNuova;
    }

    static void numeriPariDispari(List<Integer> lista, boolean pari) {
        System.out.println(pari ? "valori in posizioni pari: " : "valori in posizioni dispari: ");

        for (int i = 0; i < lista.size(); i++) {
            if (pari && i % 2 == 0) {
                System.out.print(lista.get(i) + " ");
            } else if (!pari && i % 2 != 0) {
                System.out.print(lista.get(i) + " ");
            }
        }
        System.out.println();
    }
}
