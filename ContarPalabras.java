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
public class ContarPalabras {
     public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una oración: ");
        String oracion = sc.nextLine();

        String[] palabras = oracion.split(" ");

        int cantidad = palabras.length;
        int totalLetras = 0;

        for (int i = 0; i < palabras.length; i++) {
            totalLetras += palabras[i].length();
        }

        double promedio = (double) totalLetras / cantidad;

        System.out.println("La oración tiene " + cantidad + " palabras.");
        System.out.println("La longitud promedio de las palabras es: " + promedio);

        sc.close();
    }
}
