/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO.Razonamiento;

/**
 *
 * @author JUSTINDANIELA
 */
public class amigos {

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int n1 = sc.nextInt();

        System.out.print("Ingrese el segundo número: ");
        int n2 = sc.nextInt();

        int suma1 = sumarDivisores(n1);
        int suma2 = sumarDivisores(n2);

        if (suma1 == n2 && suma2 == n1) {
            System.out.println("Los números " + n1 + " y " + n2 + " son amigos.");
        } else {
            System.out.println("No son números amigos.");
        }
    }

    public static int sumarDivisores(int numero) {
        int suma = 1; // 1 siempre es divisor propio

        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                suma += i;
            }
        }

        return suma;
    }
}

