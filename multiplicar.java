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
public class multiplicar {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("ingrese el numero de la tabla");
        int numero = sc.nextInt();
        
         for (int i = 1; i <= 10; i++) {
          System.out.printf("%-3d x %-3d = %-4d\n", numero, i, numero * i);
         }
         
          sc.close();
    }
    
}
