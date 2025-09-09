/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio2;

/**
 *
 * @author leo
 */
public class ContaDemo {
    public static void main(String[] args) {
        
        Conta c1 = new Conta("Leandro", "2345-4", 500.00);
        
        c1.depositarValor(0);
        c1.retirarValor(300.00);
        c1.consultarValorDisponivel();
        
        System.out.println("Saldo Final = R$ " + c1.consultarValorDisponivel());
        
        
        
    }
}
