/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package esercitazione8.pkg1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author gabri
 */
public class EQReport implements Iterable<EQEvent> {
    private String nome;
    List<EQEvent> eventi;
    
    public EQReport(String nome) {
        this.nome = nome;
        eventi = new ArrayList<EQEvent>();
    }
    
    public void addEvent(EQEvent e) {
        eventi.add(e);
    }
    
    public void sort() {
        eventi.sort(null);
    }
    
    public void sort(Comparator<EQEvent> c) {
        eventi.sort(c);
    }
    
    public static EQReport readFromTextFile(String filename) {
        
        //Istanzio un EQReport per prendere dal file i vari eventi e inserirli qui
        EQReport eqr = new EQReport("Report from textfile: " + filename);
        
        //
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            
            //Questa sarà la linea che il BufferedReader leggerà
            String line;
            
            //line = alla linea letta da reader
            while((line = reader.readLine()) != null) {
                
                EQEvent e = new EQEvent();
                
                Scanner i = new Scanner(line);
                i.useLocale(Locale.US);
                i.useDelimiter("\\|");
                
                e.setEventID(i.next());
                e.setTime(LocalDateTime.ofInstant(Instant.parse(i.next()+"Z"), ZoneId.systemDefault()));
                e.setLatitude(i.nextDouble());
                e.setLongitude(i.nextDouble());
                e.setDepthkm(i.nextDouble());
                e.setAuthor(i.next());
                e.setCatalog(i.next());
                e.setContributor(i.next());
                e.setContributorID(i.next());
                e.setMagType(i.next());
                e.setMagnitude(i.nextDouble());
                e.setMagAuthor(i.next());
                e.setEventLocationName(i.next());
                
                eqr.addEvent(e);
            }
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return eqr;
    }
    
    public static void printToTextFile(EQReport eqr, String filename) {
        
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            
           for(EQEvent e : eqr) {
                
                writer.write(
                    e.getEventID() + '|' +
                    e.getTime() + '|' +
                    e.getLatitude() + '|' +
                    e.getLongitude() + '|' +
                    e.getDepthkm() + '|' +
                    e.getAuthor() + '|' +
                    e.getCatalog() + '|' +
                    e.getContributor() + '|' +
                    e.getContributorID() + '|' +
                    e.getMagAuthor() + '|' +
                    e.getMagnitude() + '|' +
                    e.getMagAuthor() + '|' +
                    e.getEventLocationName() + '\n');
                            
            }
            
        } catch (IOException ex) {
            Logger.getLogger(EQReport.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    @Override
    public String toString() {
        return "EQReport{" + "nome=" + nome + " \n" + eventi + "}";
    }

    @Override
    public Iterator<EQEvent> iterator() {
        return eventi.iterator();
    }
    
}
