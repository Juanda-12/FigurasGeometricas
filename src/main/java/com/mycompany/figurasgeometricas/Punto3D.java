/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figurasgeometricas;

/**
 *
 * @author User
 */
public class Punto3D extends Punto{
    private int Z;
    public Punto3D(int X, int Y, int Z) {
        super(X, Y);
        this.Z= Z;
    }

    /**
     * @return the Z
     */
    public int getZ() {
        return Z;
    }
    public void imprimirCoordenadas(int x, int y, int z){
        System.out.println("Punto3D: x="+x+" ; y="+y+" ; z="+z);
    }
}
