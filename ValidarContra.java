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


public class ValidarContra {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contraseña;

        System.out.println("Validador de contraseña segura");

        // Repetir hasta que la contraseña cumpla las reglas
        do {
            System.out.print("Ingrese una contraseña: ");
            contraseña = sc.nextLine();
        } while (!validarContrasena(contraseña));

        System.out.println("Contraseña válida. ¡Perfecto!");
        sc.close();
    }

    // Función que valida la contraseña y devuelve true si cumple todo
    public static boolean validarContrasena(String pwd) {

        if (pwd.length() < 8) {
            System.out.println("La contraseña debe tener al menos 8 caracteres.");
            return false;
        }

        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneNumero = false;

        // revisar letra por letra
        for (int i = 0; i < pwd.length(); i++) {
            char c = pwd.charAt(i);

            if (Character.isUpperCase(c)) {
                tieneMayus = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinus = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }

        if (!tieneMayus) {
            System.out.println("La contraseña debe contener al menos una letra mayúscula.");
        }
        if (!tieneMinus) {
            System.out.println("La contraseña debe contener al menos una letra minúscula.");
        }
        if (!tieneNumero) {
            System.out.println("La contraseña debe contener al menos un número.");
        }

        return tieneMayus && tieneMinus && tieneNumero;
    }
}




