/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas;

/**
 *
 * @author User
 */
public class Linea extends Punto{
    private int X2;
    private int Y2;
    public Linea(int X, int Y, int X2, int Y2) {
        super(X, Y);
        this.X2 = X2;
        this.Y2 = Y2;
    }
    /**
     * 
     * @param X
     * @param X2
     * @param Y
     * @param Y2 
     */
    public void imprimirCoordenadas(int X, int X2, int Y, int Y2){
        System.out.println("Linea: Punto#1: x="+X+" ; y="+Y+" Punto#2: x="+X2+" ; y="+Y2);
    }

    /**
     * @return the X2
     */
    public int getX2() {
        return X2;
    }

    /**
     * @return the Y2
     */
    public int getY2() {
        return Y2;
    }
}
