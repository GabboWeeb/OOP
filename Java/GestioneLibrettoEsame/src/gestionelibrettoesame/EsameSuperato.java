/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionelibrettoesame;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author gabri
 */
public class EsameSuperato implements Comparable<EsameSuperato>, Serializable {
    
    private static int contatore;
    
    static {
        contatore = 1;
    }
    
    private final int id;
    private final String matricolaStudente;
    private final LocalDate data;
    private final String nomeInsegnamento;
    private final int voto;
    
    public EsameSuperato(String matricolaStudente, LocalDate data, String nomeInsegnamento, int voto) {
        this.id = contatore++;
        this.matricolaStudente = matricolaStudente;
        this.data = data;
        this.nomeInsegnamento = nomeInsegnamento;
        this.voto = voto;
    }
    
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        
        if(o == null) return false;
        
        if(getClass() != o.getClass()) return false;
        
        final EsameSuperato other = (EsameSuperato) o;
        
        if(this.id != other.id) {
            return false;
        } 
        
        return true;
    }
    
    public String getMatricolaStudente() {
        return matricolaStudente;
    }

    public LocalDate getData() {
        return data;
    }

    public String getNomeInsegnamento() {
        return nomeInsegnamento;
    }

    public int getVoto() {
        return voto;
    }

    public int getId() {
        return id;
    }
    
    @Override
    public int hashCode() {
        int hash = 7;
        hash = 53 * hash + this.id;
        return hash;
    }
    
    @Override
    public int compareTo(EsameSuperato o) {
        return Integer.compare(this.id, o.id);
    }
    
    @Override
    public String toString(){
        return "*EsameSuperato" + "\nmatricola=" + matricolaStudente
                + "\ndataSuperamento=" + data +
                "\nnomeEsame=" + nomeInsegnamento + 
                "\nvoto=" + voto + '\n';
    
    }
}
