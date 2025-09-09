/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/* código com ajuda do copilot*/

package Exercicio4;

import java.util.Scanner;

/**
 *
 * @author leo
 */
public class ProdutoDemo {
    public static void main(String[] args) {
        
        String nomeDigitado;
        boolean encontrado;
        
        Scanner leitor = new Scanner(System.in);
        
        Produto[] produto = new Produto[5];
        
        produto[0] = new Produto("Monitor", 900.00, 10);
        produto[1] = new Produto("Teclado", 200.00, 5);
        produto[2] = new Produto("Headphone", 400.00, 3);
        produto[3] = new Produto("Mouse", 150.00, 5);
        produto[4] = new Produto("Impressora", 1500.00,2);
        
        while(true){
            System.out.println("Digite o nome do produto ou fim para sair: ");
            nomeDigitado = leitor.next();
            
            if(nomeDigitado.equalsIgnoreCase("fim")){
                System.out.println("Encerrando busca de produtos");
                break;
            }
            encontrado = false;
            
            for (int i = 0; i < produto.length; i++ ) {
                if (produto[i].getDescricao().equalsIgnoreCase(nomeDigitado)) {
                    System.out.println("Preco R$" + produto[i].getPreco());
                    System.out.println("Saldo: " + produto[i].getSaldo() + " Unidades");
                    encontrado = true;
                    break;
                } 
            }
            if(!encontrado){
                System.out.println("Produto nao encontrado");
            }
        }
        
        leitor.close();
    }
}
