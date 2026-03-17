package es1;

import java.util.HashSet;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int elementi = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.println("Inserisci un numero: ");
                elementi = Integer.parseInt(scanner.nextLine());
                valido = true;
            } catch (NumberFormatException n) {
                System.out.println("Errore: inserisci un numero!");
            }
        }

        HashSet<String> elementiSet = new HashSet<>();
        HashSet<String> duplicatiSet = new HashSet<>();

        for (int i = 0; i < elementi; i++) {
            System.out.println("inserisci una parola: ");
            String parola = scanner.nextLine();

            if (!elementiSet.add(parola)) {
                duplicatiSet.add(parola);
            }
        }

        if (duplicatiSet.isEmpty()) {
            System.out.println("nessuna parola duplicata");
        } else {
            System.out.println("parole duplicate: ");
            for (String d : duplicatiSet) {
                System.out.println(d);
            }
        }

        System.out.println("parole distinte: ");
        System.out.println(elementiSet.size());

        if (elementiSet.isEmpty()) {
            System.out.println("nessuna parola distinta");
        } else {
            System.out.println("parole duplicate: " + elementiSet);
        }
    }
}
