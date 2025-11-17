/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO;

/**
 *
 * @author JUSTINDANIELA
 */
    // Clase base
class Figura {
    public double calcularArea() {
        return 0;
    }
}

// Subclase Cuadrado
class Cuadrado extends Figura {
    private final double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}

// Subclase Círculo
class Circulo extends Figura {
    private final double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}

// Subclase Triángulo
class Triangulo extends Figura {
    private final double base;
    private final double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}

// Clase para probar
public class Main {
    public static void main(String[] args) {

        Figura f1 = new Cuadrado(4);
        Figura f2 = new Circulo(3);
        Figura f3 = new Triangulo(5, 2);

        System.out.println("Área del cuadrado: " + f1.calcularArea());
        System.out.println("Área del círculo: " + f2.calcularArea());
        System.out.println("Área del triángulo: " + f3.calcularArea());
    }
}


