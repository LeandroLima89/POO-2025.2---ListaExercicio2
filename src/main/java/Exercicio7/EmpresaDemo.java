/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio7;

/**
 *
 * @author leo
 */
public class EmpresaDemo {
    public static void main(String[] args) {
        
        Empresa[] emp = new Empresa[5];
        
        emp[0] = new Empresa("Empresa A", 100000.00, 400);
        emp[1] = new Empresa("Empresa B", 60000.00, 30);
        emp[2] = new Empresa("Empresa C", 140000.00, 500);
        emp[3] = new Empresa("Empresa D", 200000.00, 700);
        emp[4] = new Empresa("Empresa E", 30000.00, 15);
        
        Empresa menorFuncionario = emp[0];
        
        for(int i = 0; i < emp.length; i++){
            if(emp[i].nFuncionarios < menorFuncionario.nFuncionarios){
                menorFuncionario = emp[i];
            }
        }
        System.out.println("Empresa com menor numero de funcionarios eh: " + menorFuncionario.nome);
        
        Empresa maiorCapital = emp[0];
        
        for(int i = 0; i < emp.length; i++){
            if(emp[i].capital > maiorCapital.capital){
                maiorCapital = emp[i];
            }
        }
        System.out.println("Empresa com maior capital eh: " + maiorCapital.nome);
    }
}
