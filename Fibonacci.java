/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo;

import java.util.Scanner;

/**
 *
 * @author JUSTINDANIELA
 */
public class Fibonacci {
    public static void main (String[]args){
           Scanner sc = new Scanner(System.in);
           
         System.out.print("Ingresa un numero ");
        int numero = sc.nextInt();
        int numeroAnterior1 = 0;
        int numeroAnterior2 = 1;
        int fibonacci = 0;
      
       for (int i = 0; i <= numero; i++) {
           System.out.println(fibonacci);
           fibonacci = numeroAnterior1 + numeroAnterior2;
           numeroAnterior1 = numeroAnterior2;
           numeroAnterior2 = fibonacci;
        }   
    }
}
