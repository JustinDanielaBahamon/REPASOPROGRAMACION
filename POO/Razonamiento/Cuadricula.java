/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO.Razonamiento;

/**
 *
 * @author JUSTINDANIELA
 */
public class Cuadricula {

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Ingrese Numero de filas: ");
        int n = sc.nextInt();

        System.out.print("Ingrese Numoero de columnas: ");
        int m = sc.nextInt();

        int caminos = contarCaminos(n, m);
        System.out.println("Número de caminos posibles: " + caminos);
    }

    public static int contarCaminos(int n, int m) {
        // Si solo hay 1 fila o 1 columna, solo existe un camino
        if (n == 1 || m == 1) {
            return 1;
        }

        // Recursión: sumar caminos desde arriba y desde la izquierda
        return contarCaminos(n - 1, m) + contarCaminos(n, m - 1);
    }
}
