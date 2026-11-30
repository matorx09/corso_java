package Lampadine;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Classe Lampadina.java - Definizione incapsulata con metodi di stato
public class Lampadina {
        // ATTRIBUTI PRIVATI (Information Hiding)
        private boolean accesa;
        private String colore;
        private int potenza;
        
    // COSTRUTTORE DEFAULT
    public Lampadina() {
        this.accesa = false;
        this.colore = "Luce Calda";
        this.potenza = 50;
    }
    // COSTRUTTORE PARAMETRIZZATO (Overloading)
    public Lampadina(String colore, int potenza) {
        this.accesa = false;
        this.colore = colore;
        this.potenza = potenza;
    }
    // METODI DI COMPORTAMENTO (Interfaccia Pubblica)
        public void accendi() { this.accesa = true; }
        public void spegni() { this.accesa = false; }
        public void toggle() {
        this.accesa = !this.accesa; // Inverte lo stato corrente
    }
    public boolean isAccesa() { 
        return this.accesa; 
    }
    
    public void stampaStato() {
        String statoStr = accesa ? "ACCESA [ON]" : "SPENTA [OFF]";
        System.out.println("-> Lampadina (" + colore + ", " + potenza + "W): " + statoStr);
    }
}