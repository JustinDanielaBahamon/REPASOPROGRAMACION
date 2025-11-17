/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO;

/**
 *
 * @author JUSTINDANIELA
 */
class Personaje {
    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getPoder() {
        return poder;
    }

    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " ataca a " + enemigo.getNombre() +
                           " y causa " + poder + " de daño.");

        enemigo.recibirDaño(poder);
    }

    private void recibirDaño(int daño) {
        vida -= daño;
        if (vida < 0) {
            vida = 0;
        }

        System.out.println("La vida de " + nombre + " ahora es: " + vida);
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}

public class JuegosPer {
    public static void main(String[] args) {

        Personaje p1 = new Personaje("Héroe", 100, 20);
        Personaje p2 = new Personaje("Villano", 90, 25);

        System.out.println("¡Comienza la batalla!");

        while (p1.estaVivo() && p2.estaVivo()) {
            p1.atacar(p2);

            if (!p2.estaVivo()) {
                break;
            }

            p2.atacar(p1);
        }

        if (p1.estaVivo()) {
            System.out.println(p1.getNombre() + " ganó la batalla.");
        } else {
            System.out.println(p2.getNombre() + " ganó la batalla.");
        }
    }
}

