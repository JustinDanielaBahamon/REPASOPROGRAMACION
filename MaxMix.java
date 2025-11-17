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
public class MaxMix {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números desea ingresar?: ");
        int n = sc.nextInt();

        System.out.print("Ingrese el primer número: ");
        int num = sc.nextInt();

        int max = num;
        int min = num;

        for (int i = 2; i <= n; i++) {
            System.out.print("Ingrese otro número: ");
            num = sc.nextInt();

            if (num > max) {
                max = num;
            }

            if (num < min) {
                min = num;
            }
        }

        System.out.println("El valor máximo es: " + max);
        System.out.println("El valor mínimo es: " + min);

        sc.close();
    }
}
