/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestioneristorante;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 *
 * @author gabri
 */
public class Comande {
    private Queue<Ordinazione> comanda;
    private String filename;
    
    public Comande(String filename, Boolean leggiBackup) throws IOException {
        Queue<Ordinazione> coda = null;
        if(leggiBackup) {
            try(ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(filename)))) {
                coda = (Queue<Ordinazione>) ois.readObject();
            } catch(ClassNotFoundException ex) {
                System.err.println(ex.getMessage());
            }
            this.comanda = coda;
        } else {
            this.comanda = new LinkedList<>();
        }
        this.filename = filename;
    }
    
    public synchronized void aggiungiOrdinazione(Ordinazione ordinazione) {
        comanda.add(ordinazione);
        notifyAll();
    }
    
    public synchronized Ordinazione consegnaOrdinazione() {
        while(comanda.isEmpty()) {
            try {
                wait();
            } catch(InterruptedException ex) {
                System.err.println("Errore, thread Interrotto");
            }
        }
        return comanda.remove();
        //notifyAll(); è inutile dato che si può sempre aggiungere
    }
    
    public synchronized void salvaOrdinazioni() throws IOException {
        while(comanda.isEmpty()) {
            try {
                wait();
            } catch (InterruptedException ex) {
                System.err.println("Thread Interrotto");
            }
        }
        
        try(ObjectOutputStream oos = new ObjectOutputStream (new BufferedOutputStream(new FileOutputStream(filename)))) {
            oos.writeObject(comanda);
        }
    }
        
}
