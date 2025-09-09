/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio1;

/**
 *
 * @author leo
 */
public class LampadaDemo {
    public static void main(String[] args) {
        
        Lampada lamp1 = new Lampada();
        
        lamp1.setPotencia(60);
        lamp1.Ligar();
        lamp1.Desligar();
        
        System.out.println("Potencia da lampada = " + lamp1.getPotencia() + " Watts");

    }
}
