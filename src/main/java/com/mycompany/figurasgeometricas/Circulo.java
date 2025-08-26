/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas;
public class Circulo extends Punto{
    private int radio;
    public Circulo(int X, int Y, int radio) {
        super(X, Y);
        this.radio = radio;
    }

    /**
     * @return the radio
     */
    public int getRadio() {
        return radio;
    }
    /**
     * 
     * @param X
     * @param Y
     * @param radio 
     */
    public void imprimirCoordenadas(int X, int Y, int radio){
        System.out.println("Circulo: Esquina: x="+X+" ; y="+Y+" Radio:"+radio);
    }
    
}
