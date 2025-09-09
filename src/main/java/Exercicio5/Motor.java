/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio5;

/**
 *
 * @author leo
 */
public class Motor {
    String nome;
    double potencia;
    boolean ligado;

    public Motor(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
        this.ligado = false;
    }
    
    public void Ligar(){
        ligado = true;
    }
    
    public void Desligar(){
        ligado = false;
    }

    public String getNome() {
        return nome;
    }

    public double getPotencia() {
        return potencia;
    }

    public boolean isLigado() {
        return ligado;
    }
    
    
    
}
