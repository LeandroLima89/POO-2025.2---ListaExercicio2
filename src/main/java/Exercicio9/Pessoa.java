/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio9;

/**
 *
 * @author leo
 */
public class Pessoa {
    String nome, categoria;
    int idade;
    double altura, imc;
    double peso;
    String sexo;
    

    public Pessoa(String nome, int idade, double altura, double peso, String sexo) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
        this.sexo = sexo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public double calcularIMC(){
        return peso / (altura * altura);
    }
    
    @Override
    public String toString(){
        imc = calcularIMC();
        
        if(imc <= 18.5){
            categoria = "Abaixo do peso normal";
        }else if(imc <= 25){
            categoria = "Peso normal";
        }else if(imc <= 30){
            categoria = "Acima do peso normal";
        }else{
            categoria = "Obesidade";
        }
        return nome + " Categoria do IMC: " + categoria;
    }
}
