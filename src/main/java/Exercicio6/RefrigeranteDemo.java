/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio6;

/**
 *
 * @author leo
 */
public class RefrigeranteDemo {
    public static void main(String[] args) {
        
        double troco1,troco2;
        
        Refrigerante[] refri = new Refrigerante[5];
        
        refri[0] = new Refrigerante("CocaCola" , 1.50, 40);
        refri[1] = new Refrigerante("FantaUva" , 0.90, 10);
        refri[2] = new Refrigerante("FantaLaranja" , 0.90, 8);
        refri[3] = new Refrigerante("Sprite" , 0.80, 20);
        refri[4] = new Refrigerante("Kuat" , 1.00, 100);
        
        troco1 = refri[1].efetuarVenda(5.00);
        troco2 = refri[4].efetuarVenda(5.00);
        
        System.out.println("Troco da venda 01: R$" + troco1);
        System.out.println("Troco da venda 02: R$" + troco2);
        
        System.out.println("");
        
        System.out.println("Saldo em estoque: ");
        for(int i = 0; i < refri.length; i++){
            System.out.println(refri[i].getNome() + ": " + refri[i].getQtdEstoque());
        }
        
        
    }
}
