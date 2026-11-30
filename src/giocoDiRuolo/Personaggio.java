package giocoDiRuolo;

/**
 * Classe Personaggio per la gestione di un personaggio di un videogioco.
 * Rispetta rigorosamente i principi di incapsulamento e information hiding.
 */
public class Personaggio {

    // =========================================================================
    // B - Incapsulamento (1 pt)
    // Attributi privati (Information Hiding).
    // Non esistono metodi setter per vita, livello ed esperienza: 
    // questi valori possono variare solo attraverso i metodi di gioco autorizzati.
    // =========================================================================
    private int vitaMax;
    private int vita;
    private int livello;
    private int esperienza;

    // =========================================================================
    // A - Costruttori (1,5 pt)
    // =========================================================================

    /**
     * A1 - Il costruttore senza parametri imposta vitaMax a 100, vita a 100, 
     * livello a 1 ed esperienza a 0. (0,5 pt)
     */
    public Personaggio() {
        this.vitaMax = 100;
        this.vita = 100;
        this.livello = 1;
        this.esperienza = 0;
    }

    /**
     * A2 - Il costruttore con 1 parametro imposta la vita massima al valore dato, 
     * la vita uguale alla vita massima, livello a 1 ed esperienza a 0. (0,5 pt)
     */
    public Personaggio(int vitaMax) {
        this.vitaMax = vitaMax;
        this.vita = vitaMax;
        this.livello = 1;
        this.esperienza = 0;
    }

    /**
     * A3 - Il costruttore con 2 parametri imposta anche il livello. 
     * Se il livello ricevuto è minore di 1, viene portato a 1. (0,5 pt)
     */
    public Personaggio(int vitaMax, int livello) {
        this.vitaMax = vitaMax;
        this.vita = vitaMax;
        if (livello < 1) {
            this.livello = 1;
        } else {
            this.livello = livello;
        }
        this.esperienza = 0;
    }

    // =========================================================================
    // B - Metodi (4 pt)
    // =========================================================================

    /**
     * B1 - getVita, getVitaMax e getLivello restituiscono il valore del rispettivo attributo. (0,5 pt)
     */
    public int getVita() {
        return this.vita;
    }

    public int getVitaMax() {
        return this.vitaMax;
    }

    public int getLivello() {
        return this.livello;
    }

    /**
     * B2 - subisciDanno(punti) sottrae i punti alla vita, che non scende mai sotto 0. 
     * Se i punti sono negativi non fa nulla. (0,5 pt)
     */
    public void subisciDanno(int punti) {
        if (punti <= 0) {
            return; // Se i punti sono <= 0 non fa nulla
        }
        this.vita = this.vita - punti;
        if (this.vita < 0) {
            this.vita = 0; // La vita non scende mai sotto 0
        }
    }

    /**
     * B3 - cura(punti) aumenta la vita senza superare vitaMax e restituisce true. 
     * Se il personaggio è morto o i punti sono negativi, non modifica nulla e restituisce false. (1 pt)
     */
    public boolean cura(int punti) {
        if (!isVivo() || punti <= 0) {
            return false; // Personaggio morto o punti negativi/nulli: nessuna modifica
        }
        this.vita = this.vita + punti;
        if (this.vita > this.vitaMax) {
            this.vita = this.vitaMax; // Limite massimo vitaMax
        }
        return true;
    }

    /**
     * B4 - guadagnaEsperienza(punti) somma i punti all’esperienza. Ogni 100 punti di esperienza 
     * il livello aumenta di 1 e l’esperienza residua resta in esperienza. (1 pt)
     */
    public void guadagnaEsperienza(int punti) {
        if (punti <= 0) {
            return;
        }
        this.esperienza += punti;
        this.livello += this.esperienza / 100; // Incrementa il livello ogni 100 punti
        this.esperienza %= 100;               // Calcola l'esperienza residua col modulo
    }

    /**
     * B5 - isVivo() restituisce true se la vita è maggiore di 0, altrimenti false. (0,5 pt)
     */
    public boolean isVivo() {
        return this.vita > 0;
    }

    /**
     * B6 - stampa() mostra a video vita, vita massima, livello ed esperienza usando System.out.println, 
     * un valore per istruzione. (0,5 pt)
     */
    public void stampa() {
        System.out.println("Vita attuale: " + this.vita);
        System.out.println("Vita massima: " + this.vitaMax);
        System.out.println("Livello: " + this.livello);
        System.out.println("Esperienza: " + this.esperienza);
    }

    // =========================================================================
    // Bonus (facoltativo - +1 pt)
    // Aggiungi alla classe il metodo attacca(Personaggio nemico) che infligge al nemico 
    // un danno pari al livello dell’attaccante moltiplicato per 10, e provalo nel Main.
    // =========================================================================
    public void attacca(Personaggio nemico) {
        if (nemico != null && this.isVivo()) {
            int danno = this.livello * 10;
            nemico.subisciDanno(danno);
        }
    }
}