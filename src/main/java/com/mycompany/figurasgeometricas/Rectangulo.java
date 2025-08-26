/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas;

/**
 *
 * @author User
 */
public class Rectangulo extends Cuadrado{
    private int lado2;
    public Rectangulo(int X, int Y, int lado1, int lado2) {
        super(X, Y, lado1);
        this.lado2 = lado2;
    }

    /**
     * @return the lado2
     */
    public int getLado2() {
        return lado2;
    }
    /**
     * @param X
     * @param Y
     * @param lado1
     * @param lado2 
     */
    public void imprimirCoordenadas(int X, int Y, int lado1, int lado2){
        System.out.println("Rectangulo: Esquina: x="+X+" ; y="+Y+" Lado #1:"+lado1+" Lado #2="+lado2);
    }
    
}
