/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio5;

/**
 *
 * @author leo
 */
public class MotorDemo {
    public static void main(String[] args) {
        
        Motor[] m = new Motor[5];
        
        m[0] = new Motor("Ferrari", 800.00);
        m[1] = new Motor("Mercedes", 650.00);
        m[2] = new Motor("Honda", 600.00);
        m[3] = new Motor("Bugatti", 1000.00);
        m[4] = new Motor("Renault", 500.00);
        
        m[1].Ligar();
        m[3].Ligar();
        m[4].Ligar();
        
        System.out.println("Motores Desligados: ");
        for(int i = 0; i < m.length; i++){
            if(!m[i].isLigado()){
                System.out.println(m[i].getNome() + " - Potencia " + m[i].getPotencia() + " Cavalos");
            }
        }
    }
    
        
}
