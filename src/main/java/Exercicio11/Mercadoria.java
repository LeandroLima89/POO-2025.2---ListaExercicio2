/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio11;

/**
 *
 * @author leo
 */
public class Mercadoria {
    String nome;
    double valor, total, desconto;
    int qtdEstoque;

    public Mercadoria(String nome, double valor, int qtdEstoque) {
        this.nome = nome;
        this.valor = valor;
        this.qtdEstoque = qtdEstoque;
    }
    
    /*Comprar um item        */
    public double Comprar(){
        if(qtdEstoque > 1){
            qtdEstoque = qtdEstoque - 1;
            return valor;
        }
        return 0;
    }
    
    /*Comprar varios itens - recebe parametro        */
    public double Comprar(int quantidade){
        if(qtdEstoque > quantidade){
            qtdEstoque = qtdEstoque - quantidade;
            return valor * quantidade;
        }
        return 0;
    }
    
    /*Comprar os itens com desconto        */
    public double Comprar(int quantidade, double percentualDesconto){
        if(qtdEstoque >= quantidade){
            qtdEstoque = qtdEstoque - quantidade;
            total = valor * quantidade;
            desconto = total * (percentualDesconto / 100);
            return total - desconto;
        }
        return 0;
    }
}

