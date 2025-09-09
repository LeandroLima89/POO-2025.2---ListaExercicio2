/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio2;

/**
 *
 * @author leo
 */
public class ContaDemo2 {
    public static void main(String[] args) {
        
        ContaEspecial c2 = new ContaEspecial("Joao", "1234", 100.00, 500.000);
        
        c2.depositarValor(400.00);
        c2.retirarValor(900.00);
        c2.consultarValorDisponivel();
        
        System.out.println("Saldo Final = R$ " + c2.consultarValorDisponivel());

    }
}
