/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajoRefuerzo;

/**
 *
 * @author JUSTINDANIELA
 */
import java.util.Scanner;

public class NumeroPrimo {

    public static boolean Primo(int numero) {
        if (numero <= 1) {
            return false;
        }
        
        for (int i = 2; i <= Math.sqrt(numero); i++) {
            if (numero % i == 0) {
                return false; 
            }
        }
        return true; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número inicial del rango: ");
        int inicio = sc.nextInt();

        System.out.print("Ingrese el número final del rango: ");
        int fin = sc.nextInt();

        System.out.println("\nNúmeros primos entre " + inicio + " y " + fin + ":");

        
        for (int i = inicio; i <= fin; i++) {
            if (Primo(i)) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}

