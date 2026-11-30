
package Lampadine;

import Lampadine.Lampadina;

/**
 * 
 * 
 * 
 * 
 *
 * @author mdt
 * 
 */
public class Lamp {

    public static void main(String[] args) {
        
        Lampadina L1 = new Lampadina();
        Lampadina L2 = new Lampadina("blu",100);
        L1.stampaStato();
        L2.stampaStato();
        L2.toggle();
        L2.stampaStato();
        L2.toggle();
        L2.stampaStato();
        
    }
    
}
