/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio12;

/**
 *
 * @author leo
 */
public class Funcionario {
    String nome;
    char sexo, nivel;
    String[] dependentes;
    double salario = 0;

    public Funcionario(String nome, char sexo, char nivel, String[] dependentes) {
        this.nome = nome;
        this.sexo = sexo;
        this.nivel = nivel;
        this.dependentes = dependentes;
    }
    
    public void calcularSalario(){
        switch(nivel){
            case 'T':
                salario = 2000.00;
                break;
            case 'P':
                salario = 3500.00;
                break;
            case 'S':
                salario = 5000.00;
                break;
            default:
                System.out.println("Nivel invalido");
        }
        System.out.println("Salario = R$" + salario);
    }
    
    public void mostrarDependentes(){
        if(dependentes == null){
            System.out.println("Sem dependentes");
        }else{
            for(int i = 0; i < dependentes.length; i++){
                System.out.println("Dependentes: " + dependentes[i]);
            }
                
        }
    }
    
    public boolean validarSexo(char sexo){
        return sexo == 'M' || sexo == 'F';
    }
}
