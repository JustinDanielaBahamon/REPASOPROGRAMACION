/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajoRefuerzo.POO;
import java.util.ArrayList;
/**
 *
 * @author JUSTINDANIELA
 */


 class Producto {
    private final String nombre;
    private final double precio;
    private final int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double valorTotal() {
        return precio * cantidad;
    }
}

class Inventario {
    private ArrayList<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public Producto buscarProducto(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.valorTotal();
        }
        return total;
    }
}

public class MainInventario {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        inv.agregarProducto(new Producto("Manzanas", 2000, 10));
        inv.agregarProducto(new Producto("Leche", 3500, 5));
        inv.agregarProducto(new Producto("Huevos", 500, 30));

        Producto buscado = inv.buscarProducto("Leche");

        if (buscado != null) {
            System.out.println("Producto encontrado: " + buscado.getNombre());
        } else {
            System.out.println("Producto no encontrado.");
        }

        System.out.println("Valor total del inventario: " + inv.calcularValorTotal());
    }
}

