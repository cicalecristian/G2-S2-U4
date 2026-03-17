package es3;

import java.util.HashMap;

public class Rubrica {

    private HashMap<String, String> contatti;

    public Rubrica() {
        contatti = new HashMap<>();
    }

    public void inserisci(String nome, String numero) {
        contatti.put(nome, numero);
        System.out.println("Contatto aggiunto: " + nome + " -> " + numero);
    }

    public void cancella(String nome) {
        if (contatti.containsKey(nome)) {
            contatti.remove(nome);
            System.out.println("Contatto " + nome + " cancellato.");
        } else {
            System.out.println("Contatto non trovato.");
        }
    }

    public String cercaPersona(String numero) {
        for (String nome : contatti.keySet()) {
            if (contatti.get(nome).equals(numero)) {
                return nome;
            }
        }
        return "Non trovato";
    }

    public String cercaNumero(String nome) {
        return contatti.getOrDefault(nome, "Non trovato");
    }

    public void stampaContatti() {
        if (contatti.isEmpty()) {
            System.out.println("La rubrica è vuota.");
        } else {
            System.out.println("Contatti in rubrica:");
            for (String nome : contatti.keySet()) {
                System.out.println(nome + " -> " + contatti.get(nome));
            }
        }
    }
}