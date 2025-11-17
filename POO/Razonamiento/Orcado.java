/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO.Razonamiento;

/**
 *
 * @author JUSTINDANIELA
 */
import java.util.Random;
import java.util.Scanner;

public class Orcado {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] palabras = {"computador", "java", "programacion", "clase", "variable"};
        Random random = new Random();
        String palabraSecreta = palabras[random.nextInt(palabras.length)];

        char[] progreso = new char[palabraSecreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int intentos = 6;
        boolean ganado = false;

        while (intentos > 0 && !ganado) {
            System.out.println("Palabra: " + String.valueOf(progreso));
            System.out.println("Intentos restantes: " + intentos);
            System.out.print("Ingrese una letra: ");
            char letra = sc.next().toLowerCase().charAt(0);

            boolean acierto = false;

            for (int i = 0; i < palabraSecreta.length(); i++) {
                if (palabraSecreta.charAt(i) == letra) {
                    progreso[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) {
                intentos--;
                System.out.println("La letra no está en la palabra.");
            } else {
                System.out.println("Letra correcta.");
            }

            if (String.valueOf(progreso).equals(palabraSecreta)) {
                ganado = true;
            }
        }

        if (ganado) {
            System.out.println("Ganó. La palabra era: " + palabraSecreta);
        } else {
            System.out.println("Perdió. La palabra era: " + palabraSecreta);
        }
    }
}

