/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas;

/**
 *
 * @author User
 */
public class Cuadrado extends Punto {
    private int lado1;
    public Cuadrado(int X, int Y, int lado1) {
        super(X, Y);
        this.lado1 = lado1;
    }

    /**
     * @return the lado1
     */
    public int getLado1() {
        return lado1;
    }
    public void imprimirCoordenadas(int X, int Y, int lado1){
        System.out.println("Cuadrado: Esquina: x="+X+" ; y="+Y+" Lado:"+lado1);
    }
}
