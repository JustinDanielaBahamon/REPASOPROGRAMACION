/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO;

/**
 *
 * @author JUSTINDANIELA
 */
class Reloj {
    private int hora;
    private int minuto;
    private int segundo;

    public Reloj(int hora, int minuto, int segundo) {
        if (hora >= 0 && hora < 24) {
            this.hora = hora;
        }
        if (minuto >= 0 && minuto < 60) {
            this.minuto = minuto;
        }
        if (segundo >= 0 && segundo < 60) {
            this.segundo = segundo;
        }
    }

    public void incrementarSegundo() {
        segundo++;

        if (segundo == 60) {
            segundo = 0;
            minuto++;
        }

        if (minuto == 60) {
            minuto = 0;
            hora++;
        }

        if (hora == 24) {
            hora = 0;
        }
    }

    public String mostrarHora() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}

public class RelojDig {
    public static void main(String[] args) {
        Reloj reloj = new Reloj(23, 59, 55);

        System.out.println("Hora inicial: " + reloj.mostrarHora());

        for (int i = 0; i < 10; i++) {
            reloj.incrementarSegundo();
            System.out.println("Hora: " + reloj.mostrarHora());
        }
    }
}

