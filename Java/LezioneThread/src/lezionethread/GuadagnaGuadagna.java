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
public class GuadagnaGuadagna implements Runnable {
    
    private ContoCorrente c;
    private int periodo;
    
    public GuadagnaGuadagna(ContoCorrente c, int periodo) {
        this.c = c;
        this.periodo = periodo;
    }
    
    @Override
    public void run() {
        Random r = new Random(23500);
        
        //isInterrupted è quando il ciclo è attivo, quando sta eseguendo l'operazione
        while(!Thread.currentThread().isInterrupted()) {
            try {
                //Qui invece non è attivo
                Thread.sleep(periodo);
                
            } catch (InterruptedException ex) {
                //Se non restituisco, il thread continua ad essere eseguito
                return;
            }
            
            double importo = 50*(r.nextInt(19) + 1);
            
            //Sincronizzazione sui thread
            synchronized(c) {
                c.versa(importo);
                System.out.println("Il thread " + Thread.currentThread().getName()+ " ha versato " + importo + ". Nuovo saldo: " + c.getSaldo());
            }
        }
        
    }
    
}
