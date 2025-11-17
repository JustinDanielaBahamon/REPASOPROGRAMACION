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

public class Calculadoraedad {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
  
        System.out.print("Ingresar su dia de nacimiento: ");
        int diaNac = sc.nextInt();

        System.out.print("Ingresar su mes de nacimiento: ");
        int mesNac = sc.nextInt();

        System.out.print("Ingresar su anios de nacimiento: ");
        int añoNac = sc.nextInt();

        int diaACTUAL = 16;
        int mesACTUAL = 11;
        int añoACTUAL = 2025;

        int años = añoACTUAL - añoNac;
        int meses = mesACTUAL - mesNac;
        int dias = diaACTUAL - diaNac;

        if (dias < 0) {
            dias += 30;     
            meses -= 1;
        }
        
        if (meses < 0) {
            meses += 12;
            años -= 1;
        }

        
        System.out.println("tu edad es: " + años);
        System.out.println("Meses: " + meses);
        System.out.println("Dias:  " + dias);
    }
}

