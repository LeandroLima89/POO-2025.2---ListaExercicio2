/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio2;

/**
 *
 * @author leo
 */
public class Conta {
    String nomeCliente;
    String numeroConta;
    double saldo;
    
    public Conta(String nomeCliente, String numeroConta, double saldoInicial){
        this.nomeCliente = nomeCliente;
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }
    public void depositarValor(double valor){
        if(valor > 0){
            saldo = saldo + valor;
            System.out.println("Deposito de R$" + valor + " confirmado");
        }
    }
    
    public boolean retirarValor(double valor){
        if(valor <= 0){
            return false;
        }
        if(valor > saldo){
            System.out.println("Saldo insuficiente");
            return false;
        }else{
            saldo = saldo - valor;
            System.out.println("Saque de R$" + valor + " confirmado");
            return true;
        }
    }
    
    public double consultarValorDisponivel(){
        return saldo;
    }

}
