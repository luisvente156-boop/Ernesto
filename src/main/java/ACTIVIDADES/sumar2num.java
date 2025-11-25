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
public class sumar2num {
    public static void main ( String [] args ){
        int numero1;
        int numero2;
        int suma;
        
        Scanner teclado = new Scanner (System.in);
     
        System.out.print("ingrese numero1: ");
        numero1 = teclado.nextInt();
        System.out.print("ingrese numero2: ");
        numero2 = teclado.nextInt();
        suma = numero1+numero2;
        System.out.print("la suma es:"+suma);
}
}