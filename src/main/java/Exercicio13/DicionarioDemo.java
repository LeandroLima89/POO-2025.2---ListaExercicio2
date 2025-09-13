/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio13;

/**
 *
 * @author leo
 */
public class DicionarioDemo {
    public static void main(String[] args) {
        
        String[] palavras = {"Java", "Funcionario", "Aluno", "Futebol"};
        String[] significados = {"Linguagem de programacao", "Pessoa que trabalha", "Pessoa que estuda",
            "Modalidade de esporte"};
        
        Dicionario dic = new Dicionario(palavras, significados);
        
        System.out.println("Significado da primeira palavra:");
        System.out.println(dic.pesquisar());
        
        System.out.println("Siginificado da palavra 'Funcionario': ");
        System.out.println(dic.pesquisar("Funcionario"));
        
        System.out.println("Significado na palavra no indice 2: ");
        System.out.println(dic.pesquisar(3));
        
        System.out.println("Validando palavra: ");
        System.out.println(dic.validarPalavra("Java"));
    }
}

