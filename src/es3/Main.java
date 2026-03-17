package es3;

public class Main {
    static void main(String[] args) {
        Rubrica rubrica = new Rubrica();

        rubrica.inserisci("Mario", "12345");
        rubrica.inserisci("Luca", "67890");
        rubrica.inserisci("Anna", "54321");

        rubrica.stampaContatti();

        System.out.println("Numero di Luca: " + rubrica.cercaNumero("Luca"));

        System.out.println("Persona con numero 67890: " + rubrica.cercaPersona("67890"));

        rubrica.cancella("Mario");

        rubrica.stampaContatti();
    }
}
