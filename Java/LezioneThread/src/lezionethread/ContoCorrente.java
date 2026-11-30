/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lezionethread;

/**
 *
 * @author gabri
 */
public class ContoCorrente {
    
    private double saldo;
    
    public ContoCorrente(double saldo) {
        this.saldo = saldo;
    }
    
    //Sincronizzazione direttamente sulla risorsa condivisa, ma classe non thread-safe
    public /*synchronized*/ double getSaldo() {
        return saldo;
    }
    
    public void versa(double importo) {
        if(importo <= 0) {
            throw new RuntimeException("Non è possibile versare " + importo);
        }
        //Sincronizzazione sulla risorsa thread-safe
        //synchronized(this) {
            saldo += importo;
        //}
    }
    
    public void preleva(double importo) {
        if(importo <= 0 || importo > saldo) {
            throw new RuntimeException("Non è possibile prelevare " + importo);
        }
        
        //Sincronizzazione sulla risorsa thread-safe
        //synchronized(this) {
            saldo -= importo;
        //}
    }
    
}
