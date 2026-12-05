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
public class Cameriere implements Runnable {
    private final String nome;
    private final Comande comande;
    private final Random r;
    
    public Cameriere(String nome, Comande comande) {
        this.nome = nome;
        this.comande = comande;
        this.r = new Random(12);
    }
    
    @Override
    public void run() {
        Menu menu = new Menu();
        while(!Thread.currentThread().isInterrupted()) {
            int tavolo = 1 + r.nextInt(5);
            int quantita = 1+ r.nextInt(4);
            
            String piatto = menu.getPiatto();
            
            try {
                Thread.sleep(5000 + r.nextInt(5000));
            } catch(InterruptedException ex) {
                System.err.println("Thread interrotto");
            }
                
            Ordinazione ordinazione = new Ordinazione(piatto, tavolo, quantita);
            comande.aggiungiOrdinazione(ordinazione);
            System.out.println("Ordinazione preda da: " + nome + ": "+ ordinazione);
        }
    }
    
}
