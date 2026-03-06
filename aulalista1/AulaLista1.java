/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package aulalista1;

import java.util.Scanner;

/**
 *
 * @author Lucas Siqueira
 */

class TrianguloRetangulo {

    private double c1;
    private double c2;
    private double h;

    // SETTERS
    public void setC1(double c1){
        this.c1 = c1;
    }

    public void setC2(double c2){
        this.c2 = c2;
    }

    // GETTERS
    public double getC1(){
        return c1;
    }

    public double getC2(){
        return c2;
    }

    // Método para calcular a hipotenusa
    double calculaHipotenusa() {
        h = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
        return h;
    }

    // Método para calcular a área
    double calculaArea() {
        return (c1 * c2) / 2;
    }
}

public class AulaLista1 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        TrianguloRetangulo t = new TrianguloRetangulo();
        
        System.out.print("Digite o valor do cateto 1: ");
        t.setC1(sc.nextDouble());
        
        System.out.print("Digite o valor do cateto 2: ");
        t.setC2(sc.nextDouble());
        
        double hipotenusa = t.calculaHipotenusa();
        double area = t.calculaArea();
        
        System.out.println("Hipotenusa: " + hipotenusa);
        System.out.println("Area do triangulo: " + area);
        
    }
    
}