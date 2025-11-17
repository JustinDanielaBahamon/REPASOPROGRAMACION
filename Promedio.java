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
public class Promedio {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el numero de estudiantes ");
        int n = sc.nextInt();

        double[] notas = new double[n];
        double suma = 0;

     
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
        }

        
        double promedio = suma / n;

       
        int encima = 0;
        for (int i = 0; i < n; i++) {
            if (notas[i] > promedio) {
                encima++;
            }
        }

         
        System.out.println("Promedio general: " + promedio);
        System.out.println("Estudiantes por encima del promedio: " + encima);

        sc.close();
    }
}

