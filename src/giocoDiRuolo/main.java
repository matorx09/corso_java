package giocoDiRuolo;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);

        // =========================================================================
        // C1 - Creare tre oggetti Personaggio, uno per ogni costruttore, 
        // e chiamare stampa() su ciascuno. (0,5 pt)
        // =========================================================================
        System.out.println("=== 1. CREAZIONE E STAMPA DEI PERSONAGGI ===");
        Personaggio p1 = new Personaggio();            // Costruttore senza parametri
        Personaggio p2 = new Personaggio(150);         // Costruttore con 1 parametro
        Personaggio p3 = new Personaggio(200, 3);       // Costruttore con 2 parametri

        System.out.println("\n--- Personaggio 1 ---");
        p1.stampa();

        System.out.println("\n--- Personaggio 2 ---");
        p2.stampa();

        System.out.println("\n--- Personaggio 3 ---");
        p3.stampa();

        // =========================================================================
        // C2 - Chiedere all’utente quanti danni infliggere al primo personaggio, 
        // chiamare subisciDanno e poi isVivo, scrivendo a video se il personaggio è ancora in vita. (0,5 pt)
        // =========================================================================
        System.out.println("\n=== 2. DANNO AL PRIMO PERSONAGGIO ===");
        System.out.print("Inserisci i punti di danno da infliggere al primo personaggio (P1): ");
        int danni = tastiera.nextInt();
        
        p1.subisciDanno(danni);

        if (p1.isVivo()) {
            System.out.println("Esito: Il personaggio P1 è ancora IN VITA! (Vita residua: " + p1.getVita() + ")");
        } else {
            System.out.println("Esito: Il personaggio P1 è MORTO.");
        }

        // =========================================================================
        // C3 - Chiedere all’utente quanti punti di cura assegnare al primo personaggio 
        // e scrivere a video, in base al valore restituito da cura, se la cura è riuscita oppure no. (0,5 pt)
        // =========================================================================
        System.out.println("\n=== 3. CURA DEL PRIMO PERSONAGGIO ===");
        System.out.print("Inserisci i punti di cura da assegnare al primo personaggio (P1): ");
        int puntiCura = tastiera.nextInt();

        boolean curaRiuscita = p1.cura(puntiCura);
        if (curaRiuscita) {
            System.out.println("Esito: Cura RIUSCITA! (Vita attuale: " + p1.getVita() + ")");
        } else {
            System.out.println("Esito: Cura FALLITA! (Il personaggio è morto o i punti inseriti sono negativi/nulli)");
        }

        // =========================================================================
        // C4 - Chiedere all’utente quanta esperienza guadagna il secondo personaggio 
        // e stamparne il nuovo livello. (0,5 pt)
        // =========================================================================
        System.out.println("\n=== 4. ESPERIENZA E LIVELLO DEL SECONDO PERSONAGGIO ===");
        System.out.print("Inserisci i punti esperienza da assegnare al secondo personaggio (P2): ");
        int exp = tastiera.nextInt();

        p2.guadagnaEsperienza(exp);
        System.out.println("Esito: Il nuovo livello di P2 è: " + p2.getLivello());

        // =========================================================================
        // C5 - Provare a scrivere l’istruzione p1.vita = 9999; nel Main. 
        // Riportare in un commento l’errore segnalato dal compilatore e spiegare brevemente perché si verifica. (0,5 pt)
        // =========================================================================
        
        // p1.vita = 9999; // <--- Riga commentata per consentire la compilazione del programma

        /*
         * =================================================================================
         * ERRORE DEL COMPILATORE:
         * "vita has private access in giocoDiRuolo.Personaggio"
         * 
         * SPIEGAZIONE DEL PERCHÉ SI VERIFICA:
         * L'attributo 'vita' è stato dichiarato con visibilità 'private' per applicare 
         * i principi fondamentali di Incapsulamento e Information Hiding.
         * Di conseguenza, la variabile non è accessibile direttamente dall'esterno della classe 
         * Personaggio (come all'interno della classe Main), ma può essere letta e modificata 
         * esclusivamente attraverso le funzioni pubbliche consentite (es. getVita(), subisciDanno(), cura()).
         * =================================================================================
         */

        // =========================================================================
        // Bonus (facoltativo - +1 pt)
        // Prova del metodo attacca nel Main.
        // =========================================================================
        System.out.println("\n=== BONUS: ATTACCO TRA PERSONAGGI ===");
        System.out.println("Vita di P2 prima dell'attacco: " + p2.getVita());
        System.out.println("P3 (Livello " + p3.getLivello() + ") attacca P2...");
        
        p3.attacca(p2); // Infligge un danno pari a livello di P3 * 10 = 30 punti
        
        System.out.println("Vita di P2 dopo l'attacco di P3: " + p2.getVita());

        tastiera.close();
    }
}