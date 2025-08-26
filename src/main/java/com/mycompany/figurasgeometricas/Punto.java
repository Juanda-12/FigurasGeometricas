/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas;

/**
 *
 * @author User
 */
public class Punto {
    private int X;
    private int Y;
    public Punto(int X, int Y){
        this.X = X;
        this.Y = Y;
    }

    /**
     * @return the X
     */
    public int getX() {
        return X;
    }

    /**
     * @param X the X to set
     */
    public void setX(int X) {
        this.X = X;
    }

    /**
     * @return the Y
     */
    public int getY() {
        return Y;
    }

    /**
     * @param Y the Y to set
     */
    public void setY(int Y) {
        this.Y = Y;
    }
    /**
     * @param X
     * @param Y 
     */
    public void imprimirCoordenadas(int X, int Y){
        System.out.println("Punto: x="+X+"; y="+Y);
    }
}
