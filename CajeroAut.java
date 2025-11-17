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
public class CajeroAut {
   


    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        double saldo = 1000; // saldo inicial
        int opcion;

        do {
         
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Su saldo actual es: " + saldo);

            } else if (opcion == 2) {
                System.out.print("Ingrese el valor a depositar: ");
                double deposito = sc.nextDouble();
                saldo += deposito;
                System.out.println("Depósito exitoso. Nuevo saldo: " + saldo);

            } else if (opcion == 3) {
                System.out.print("Ingrese el valor a retirar: ");
                double retiro = sc.nextDouble();

                if (retiro > saldo) {
                    System.out.println("Fondos insuficientes.");
                } else {
                    saldo -= retiro;
                    System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
                }

            } else if (opcion == 4) {
                System.out.println("Saliendo del cajero...");
            } else {
                System.out.println("Opción inválida, intente nuevamente.");
            }

        } while (opcion != 4);

        sc.close();
}}


