/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio4;

/**
 *
 * @author leo
 */
public class Produto {
    String descricao;
    double preco;
    int saldo;

    public Produto(String descricao, double preco, int saldo) {
        this.descricao = descricao;
        this.preco = preco;
        this.saldo = saldo;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getPreco() {
        return preco;
    }


    public int getSaldo() {
        return saldo;
    }

    boolean equalsIgnoreCase(String nomeDigitado) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
    
}
