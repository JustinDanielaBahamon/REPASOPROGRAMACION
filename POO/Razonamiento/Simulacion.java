/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO.Razonamiento;

/**
 *
 * @author JUSTINDANIELA
 */
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class Simulacion {

    public static void main(String[] args) {

        java.util.Scanner sc = new java.util.Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese la cantidad de clientes: ");
        int cantidadClientes = sc.nextInt();

        Queue<Integer> cola = new LinkedList<>();

        
        for (int i = 1; i <= cantidadClientes; i++) {
            int tiempoAtencion = random.nextInt(10) + 1;
            cola.add(tiempoAtencion);
        }

        int tiempoTotal = 0;
        int tiempoAcumuladoEspera = 0;

        int numeroCliente = 1;

        while (!cola.isEmpty()) {
            int tiempo = cola.poll();

            tiempoAcumuladoEspera += tiempoTotal; 
            tiempoTotal += tiempo; 

            System.out.println("Cliente " + numeroCliente +
                    "  Atención: " + tiempo +
                    "  Esperó: " + (tiempoTotal - tiempo));

            numeroCliente++;
        }

        double promedioEspera = (double) tiempoAcumuladoEspera / cantidadClientes;

        System.out.println("Tiempo total de atención: " + tiempoTotal);
        System.out.println("Tiempo promedio de espera por cliente: " + promedioEspera);
    }
}

