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
public class gradoscelcius {
      public static void main ( String [] args ){
          double celcius;
          double fahrenheit;
          
           Scanner teclado = new Scanner (System.in);
           System.out.print("ingrese grados celcius: ");
           celcius = teclado.nextDouble();
           fahrenheit = (celcius*9/5)+32;
           System.out.print("los grados celcius son:"+fahrenheit);
      }
}
