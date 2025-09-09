/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio2;

/**
 *
 * @author leo
 */
public class ContaEspecial extends Conta {
    
    double limite;
    
    public ContaEspecial(String nomeCliente, String numeroConta, double saldoInicial, double limite) {
        super(nomeCliente, numeroConta, saldoInicial);
        this.limite = limite;
    }
    
    @Override
    public boolean retirarValor(double valor){
        if(valor <= 0){
            return false;
        }
        if(valor > (saldo + limite)){
            System.out.println("Saldo insuficiente");
            return false;
        }else{
            saldo = saldo - valor;
            System.out.println("Saque de R$" + valor + " confirmado");
            return true;
        }
    }
    
    @Override
    public double consultarValorDisponivel(){
    return saldo + limite;
    }
    
   
        
}
