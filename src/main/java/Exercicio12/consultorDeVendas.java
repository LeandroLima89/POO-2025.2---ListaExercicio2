/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio12;

/**
 *
 * @author leo
 */
public class consultorDeVendas extends Funcionario {
    
    double valorBonusMensal, salarioBase = 0, salarioTotal;
    
    public consultorDeVendas(String nome, char sexo, char nivel, String[] dependentes) {
        super(nome, sexo, nivel, dependentes);
    }
    
    @Override
    public void calcularSalario(){
        switch(nivel){
           case 'T':
                salarioBase = 2000.00;
                break;
            case 'P':
                salarioBase = 3500.00;
                break;
            case 'S':
                salarioBase = 5000.00;
                break;
            default:
                System.out.println("Nivel invalido"); 
        }
        salarioTotal = salarioBase + valorBonusMensal;
        System.out.println("Salario com a bonificacao = R$" + salarioTotal );
    }
    
}
