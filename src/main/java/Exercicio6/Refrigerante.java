/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio6;

/**
 *
 * @author leo
 */
public class Refrigerante {
    String nome;
    double preco;
    int qtdEstoque;

    public Refrigerante(String nome, double preco, int qtdEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
    }
    
    public double efetuarVenda(double vlrPago){
        if(qtdEstoque > 0 && vlrPago >= preco){
            qtdEstoque = qtdEstoque - 1;
        }
        return vlrPago - preco;
    }   

    public String getNome() {
        return nome;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }
    
    
}
