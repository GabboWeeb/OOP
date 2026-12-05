/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestioneristorante;

import java.util.Random;

/**
 *
 * @author gabri
 */
public class Cuoco implements Runnable {

    private final Comande comande;
    private final Random r;
    
    public Cuoco(Comande comande) {
        this.comande = comande;
        this.r = new Random(24);
    }
    
    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()) {
            Ordinazione ordinazione = comande.consegnaOrdinazione();
            try {
                Thread.sleep(5000 + r.nextInt(5000));
            } catch(InterruptedException ex) {
                System.err.println("Thread interrotto");
            }
                
            System.out.println("Piatto pronto: " + ordinazione);
        }
    }
    
}
