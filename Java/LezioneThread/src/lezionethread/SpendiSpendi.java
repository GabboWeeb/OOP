/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lezionethread;

import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author gabri
 */
public class SpendiSpendi implements Runnable {
    private ContoCorrente c;
    private int periodo;
    
    public SpendiSpendi(ContoCorrente c, int periodo) {
        this.c = c;
        this.periodo = periodo;
    }

    @Override
    public void run() {
        Random r = new Random(12500);
        
        while(!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(periodo);
            } catch (InterruptedException ex) {
                return;
            }
            
            double importo = 50*(r.nextInt(19) + 1);
            
            //Sincronizzazione sui thread
            synchronized(c) {
                c.preleva(importo);
                System.out.println("Il thread " + Thread.currentThread().getName() + " ha prelevato " + importo + ". Nuovo saldo: " + c.getSaldo());
            }
        }
    }
    
}
