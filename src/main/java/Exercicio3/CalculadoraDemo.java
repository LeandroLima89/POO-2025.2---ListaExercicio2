/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio3;

/**
 *
 * @author leo
 */
public class CalculadoraDemo {
    public static void main(String[] args) {
        
        Calculadora calculador = new Calculadora();
        
        double totalSoma = calculador.Somar(2, 2);
        double totalSubtracao = calculador.Subtrair(10, 4);
        double totalMultiplicacao = calculador.Multiplicar(100, 2);
        double totalDivisao = calculador.Dividir(15, 0);
        
        System.out.println("Soma = " + totalSoma);
        System.out.println("Subtracao = " + totalSubtracao);
        System.out.println("Multiplicacao = " + totalMultiplicacao);
        System.out.println("Divisao = " + totalDivisao);
        
    }
}
