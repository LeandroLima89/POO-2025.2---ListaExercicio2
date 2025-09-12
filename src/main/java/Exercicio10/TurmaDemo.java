/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio10;

/**
 *
 * @author leo
 */
public class TurmaDemo {
    public static void main(String[] args) {
        
        float media;
        
        String[] nomeAluno = {"Ana", "Maria", "Joao", "Jose", "Carlos", "Andre", "Leandro", "Teresa", "Marcos", "Juca"};
        
        float[] nota = {8.0f, 7.5f, 6.5f, 7.0f, 9.2f, 8.5f, 7.8f, 9.0f, 7.7f, 6.8f};
        
        Turma t1 = new Turma(nomeAluno, nota);
        
        t1.imprimirAlunos();
        media = t1.calcularMediaNota();
        System.out.println("Media da turma: " + media);
    }
}
