/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio1;

/**
 *
 * @author leo
 */
public class Lampada {
    int potencia;
    boolean estado;

    public Lampada() {
        this.potencia = 0;
        this.estado = false;
    }

    public Lampada(int potencia) {
        this.potencia = potencia;
        this.estado = false;
    }
    
    public void Ligar(){
        estado = true;
        System.out.println("Lampada ligada");
    }
    
    public void Desligar(){
        estado = false;
        System.out.println("Lampada desligada");
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    
            
}

