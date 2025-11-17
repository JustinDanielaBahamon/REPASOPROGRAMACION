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
public class adivinarN {
    
    public static void main (String [] args){
          Scanner sc = new Scanner(System.in);
          
          System.out.print("ingrese un numero de 1 a 50:" );
          int Numero = sc.nextInt();
          
         int random = (int)(Math.random() * 50) + 1;

          while(Numero != random ){
              if (Numero > random){
               System.out.print("el numero es mas bajo: "); 
               
           } else if(Numero < random){
             System.out.print("el numero es mas alto: ");
          }
           System.out.print("ingrese otro numero:" );
            Numero = sc.nextInt();
          
          }
          
          System.out.print("adivinaste el numero felicidades "); 
    }
    
}
