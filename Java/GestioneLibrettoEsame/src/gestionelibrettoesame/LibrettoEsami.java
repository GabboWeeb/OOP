/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionelibrettoesame;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author gabri
 */
public class LibrettoEsami implements Serializable {
    private Map<String, TreeSet<EsameSuperato>> libretto;
    
    private static int cont;
    
    static {
        cont = 0;
    }
    
    public LibrettoEsami() {
        this.libretto = new TreeMap<>();
    }
    
    public void aggiungi(EsameSuperato s) {
        if(libretto.containsKey(s.getNomeInsegnamento())) {
            TreeSet<EsameSuperato> m = libretto.get(s.getNomeInsegnamento());
            m.add(s);
        } else {
            TreeSet<EsameSuperato> f = new TreeSet<>();
            f.add(s);
            libretto.put(s.getNomeInsegnamento(), f);
        }
        
        cont++;
    }
    
    public LibrettoEsami leggiDaFile(String filename) throws FileNotFoundException {
        LibrettoEsami libretto = new LibrettoEsami();
        
        try(Scanner i = new Scanner(new FileReader(filename))) {
            i.useDelimiter(",|\\n");
                
            EsameSuperato s;
            
            while(i.hasNext()) {
                s = new EsameSuperato(i.next(), LocalDate.parse(i.next()), i.next(), i.nextInt());
                libretto.aggiungi(s);
            }
        }
        
        return libretto;
    }
    
    public void stampaPerInsegnamento(){
        String s = "Esami presenti nel libretto: " + cont + "\nElenco:\n";
        System.out.println(s);
        for(Map.Entry<String,TreeSet<EsameSuperato>> b : libretto.entrySet()){
            System.out.println(b.getValue());
        }
    }
    
    public void stampaInsegnamento(String insegnamento){
        for(Map.Entry<String,TreeSet<EsameSuperato>> b : libretto.entrySet()){
            if(b.getKey().equals(insegnamento))
                System.out.println(b.getValue());
                    
        }
    }
    
    public void stampaMatricola(String matricola){
        for(Map.Entry<String,TreeSet<EsameSuperato>> b : libretto.entrySet()){
            for(EsameSuperato m:b.getValue()){
                if(m.getMatricolaStudente().equals(matricola))
                    System.out.println(m);
            }
        }
    }
    
    public LibrettoEsami leggiBinSer(String filename) throws FileNotFoundException, IOException {
        LibrettoEsami a = null; 
        
        try (ObjectInputStream ois = new ObjectInputStream(
            new BufferedInputStream(
                new FileInputStream(filename)))) {
           
            a = (LibrettoEsami) ois.readObject();
        
        } catch (Exception ex) {
            Logger.getLogger(LibrettoEsami.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return a;

    }
    
    public void salvaBinSer(String filename) throws FileNotFoundException, IOException {
        
        try(ObjectOutputStream oos = new ObjectOutputStream(
            new BufferedOutputStream(
                new FileOutputStream(filename)))) {
            oos.writeObject(this);
        }
    }
    
    public List<EsameSuperato> getLibrettoOrdinato(CriterioOrdinamento criterio) {
    
        // Creazione di una lista da ordinare in base a CriterioOrdinamento
        List<EsameSuperato> allExams = new ArrayList<>();

        for (TreeSet<EsameSuperato> elencoEsami : libretto.values()) {
            if (elencoEsami != null) {
                allExams.addAll(elencoEsami);
            }
        }

        Comparator<EsameSuperato> myComparator;

        if (criterio == CriterioOrdinamento.MATRICOLA) {
            myComparator = new Comparator<EsameSuperato>() {
                @Override
                public int compare(EsameSuperato e1, EsameSuperato e2) {
                    int cmp = e1.getMatricolaStudente().compareTo(e2.getMatricolaStudente());
                    if (cmp != 0) {
                        return cmp;
                    }
                    return e1.compareTo(e2);
                }
            };
        } else {
            myComparator = new Comparator<EsameSuperato>() {
                @Override
                public int compare(EsameSuperato e1, EsameSuperato e2) {
                    int cmp = e1.getNomeInsegnamento().compareTo(e2.getNomeInsegnamento());
                    if (cmp != 0) {
                        return cmp;
                    }
                    return e1.compareTo(e2);
                }
            };
        }

        Collections.sort(allExams, myComparator);
        return allExams;
    }
}
