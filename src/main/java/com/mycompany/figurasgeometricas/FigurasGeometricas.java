/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.figurasgeometricas;

/**
 *
 * @author User
 */
public class FigurasGeometricas{
    public static void main(String[] args){
        Punto p = new Punto(5,2);
        p.imprimirCoordenadas(p.getX(),p.getY());
        Linea l = new Linea(5,3,7,5);
        l.imprimirCoordenadas(l.getX(),l.getY(), l.getX2(), l.getY2());
        Circulo c = new Circulo(1,2,5);
        c.imprimirCoordenadas(c.getX(), c.getY(), c.getRadio());
        Cuadrado cu = new Cuadrado(2,6,5);
        cu.imprimirCoordenadas(cu.getX(), cu.getY(), cu.getLado1()); 
        Rectangulo r = new Rectangulo(5,5,6,4);
        r.imprimirCoordenadas(r.getX(), r.getY(), r.getLado1(), r.getLado2());
        Punto3D pd = new Punto3D(2,3,5);
        pd.imprimirCoordenadas(pd.getX(),pd.getY(),pd.getZ());
                
    }   
}
