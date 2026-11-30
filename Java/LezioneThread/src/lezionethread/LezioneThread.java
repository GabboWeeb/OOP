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
public class LezioneThread {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws InterruptedException {
        ContoCorrente c = new ContoCorrente(1000);
        
        Thread t1 = new Thread(new GuadagnaGuadagna(c, 3000));
        Thread t2 = new Thread(new SpendiSpendi(c, 1000));
        
        t1.setName("GuadagnaGuadagna");
        t2.setName("SpendiSpendi");
        
        t1.start();
        
        Thread.sleep(5000);
        
        t2.start();
        
        Thread.sleep(15000);
        
        t1.interrupt();
        t2.interrupt();
    }
    
}
