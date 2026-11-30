/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionelibrettoesame;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author gabri
 */
public class GestioneLibrettoEsame {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        LibrettoEsami libretto = new LibrettoEsami();

        try {
            libretto = libretto.leggiDaFile("esami.txt");
        } catch (FileNotFoundException ex) {
            Logger.getLogger(GestioneLibrettoEsame.class.getName()).log(Level.SEVERE, "File esami.txt non trovato", ex);
            return;
        }

        libretto.stampaPerInsegnamento();

        System.out.println("\n--- Libretto ordinato per matricola ---");
        List<EsameSuperato> ordinato = libretto.getLibrettoOrdinato(CriterioOrdinamento.MATRICOLA);
        for (EsameSuperato esame : ordinato) {
            System.out.println(esame);
        }

        try {
            libretto.salvaBinSer("esamiSer.bin");
        } catch (IOException ex) {
            Logger.getLogger(GestioneLibrettoEsame.class.getName()).log(Level.SEVERE, "Errore durante il salvataggio binario", ex);
        }

        try {
            LibrettoEsami lib_backup = libretto.leggiBinSer("esamiSer.bin");
            if (lib_backup != null) {
                System.out.println("\n--- Backup deserializzato ---");
                lib_backup.stampaPerInsegnamento();
            }
        } catch (IOException ex) {
            Logger.getLogger(GestioneLibrettoEsame.class.getName()).log(Level.SEVERE, "Errore durante la lettura binaria", ex);
        }
    }

}
