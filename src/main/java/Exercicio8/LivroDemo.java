/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio8;

/**
 *
 * @author leo
 */
public class LivroDemo {
    public static void main(String[] args) {
        
        Livro[] livros = new Livro[4];
        
        livros[0] = new Livro("Senhor dos Aneis", 300);
        livros[1] = new Livro("Dracula", 150);
        livros[2] = new Livro("Crepusculo", 200);
        livros[3] = new Livro("Jogos Vorazes", 400);
        
            for(int i = 0 ; i < livros.length ; i++){
                System.out.println("Livro: " + livros[i].titulo + " - " + livros[i].qtdPagina + " paginas");
            }

    }
    
    
    

}
