/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio9;

/**
 *
 * @author leo
 */
public class PessoaDemo {
    public static void main(String[] args) {
        
       
        Pessoa p1 = new Pessoa("Jose", 40, 1.77, 80.5, "M");
        Pessoa p2 = new Pessoa("Joao", 32, 1.80, 102.2, "M");
        Pessoa p3 = new Pessoa("Ana", 24, 1.58, 60, "F");
        Pessoa p4 = new Pessoa("Maria", 38, 1.56, 40.2, "M");
        
        System.out.println("IMC: " + p1.calcularIMC() + " " + p1.toString());
        System.out.println("IMC: " + p2.calcularIMC() + " " + p2.toString());
        System.out.println("IMC: " + p3.calcularIMC() + " " + p3.toString());
        System.out.println("IMC: " + p4.calcularIMC() + " " + p4.toString());
        
    }
    
    
}
