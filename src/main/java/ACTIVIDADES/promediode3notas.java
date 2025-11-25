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
public class promediode3notas {
    public static void main ( String [] args ){
        double nota1;
        double nota2; 
        double nota3;
        double promedio;
        
        Scanner teclado = new Scanner (System.in);
        System.out.print("ingrese nota1: ");
        nota1 = teclado.nextDouble();
        System.out.print("ingrese nota2: ");
        nota2 = teclado.nextDouble();
        System.out.print("ingrese nota3: ");
        nota3 = teclado.nextDouble();
        promedio = (nota1+nota2+nota3) /3;
        
        System.out.print("el promedio es:"+promedio);
    }
}
