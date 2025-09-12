/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio10;

/**
 *
 * @author leo
 */
public class Turma {
    String[] nomeAluno;
    float[] nota;
    float soma = 0;

    public Turma(String[] nomeAluno, float[] nota) {
        this.nomeAluno = nomeAluno;
        this.nota = nota;
    }
    
    public float calcularMediaNota(){
        for(int i = 0; i < nota.length; i++){
            soma = soma + nota[i];
        }
        return soma / nota.length;
    }
    
    public void imprimirAlunos(){
        System.out.println("Relacao de alunos com suas notas:");
        
        for(int i = 0; i < nota.length; i++){
            System.out.println(nomeAluno[i] + " - " + nota[i]);
        }
    }
}
