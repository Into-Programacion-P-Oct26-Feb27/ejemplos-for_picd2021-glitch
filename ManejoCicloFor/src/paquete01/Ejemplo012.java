/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;

/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int suma = 0;
        
        System.out.println("Ciclo con incremente de contador de 5 en 5");            
      
        for (int i = 0; i < 10; i += 5) {
            suma = suma + i;
            System.out.printf("%d\nLa suma es: %d\n", i, suma);
            
        }
        
        System.out.println("Ciclo con incremente de contador de 3 en 3");            
        suma = 0;
        for (int i = 0; i < 10; i += 3) {
            suma = suma + i;
            System.out.printf("%d\nLa suma es: %d\n", i, suma);
        }
        
        
    }
    
}
