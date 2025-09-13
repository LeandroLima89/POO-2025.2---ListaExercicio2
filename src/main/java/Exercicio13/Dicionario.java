/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exercicio13;

/**
 *
 * @author leo
 */
public class Dicionario {
    String[] palavras;
    String[] significados;

    public Dicionario(String[] palavras, String[] significados) {
        this.palavras = palavras;
        this.significados = significados;
    }
    
    public String pesquisar(){
        if(palavras.length > 0){
            return significados[0];
        }else{
            return "Sem palavras";
        }
    }
    
    public String pesquisar(String palavra){
        for(int i = 0; i < palavras.length; i++){
            if(palavras[i] == palavra){
                return significados[i];
            }
        }
        return null;
    }
    
    public String pesquisar(int indice){
        if(indice >= 0 && indice < palavras.length){
            return significados[indice];
        }
        return null;
    }
    
    public boolean validarPalavra(String palavra){
        for(int i = 0; i < palavras.length; i++){
            if(palavras[i] == palavra){
                System.out.println("Esta palavra ja existe");
                return false;
            }
        }
        return true;
    }
}
