/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ACTIVIDADES;

import java.util.Scanner;

/**
 *
 * @author ALUMNO#
 */
public class areadeuncirculo {
    public static void main ( String [] args ){
        double radio;
        double pi = 3.1416;
        double area;
        
         Scanner teclado = new Scanner (System.in);
         System.out.print("ingresa el radio del circulo: ");
         radio = teclado.nextDouble();
         area = pi* (radio*radio);
         System.out.print("el area de un circulo es: "+area);

    } 
}
