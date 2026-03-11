package Programas;

import java.util.Scanner;

public class Proyecto_Final {

    public static void main(String[] args) {

        Scanner lectura = new Scanner(System.in);

        // Variables
        String nombre;
        double compra1, compra2, compra3;
        double totalCompras, promedioCompras;

        // Entrada de datos
        System.out.print("Ingrese nombre del cliente: ");
        nombre = lectura.nextLine();

        System.out.print("Ingrese compra 1: ");
        compra1 = lectura.nextDouble();

        System.out.print("Ingrese compra 2: ");
        compra2 = lectura.nextDouble();

        System.out.print("Ingrese compra 3: ");
        compra3 = lectura.nextDouble();

        // Proceso
        totalCompras = compra1 + compra2 + compra3;
        promedioCompras = totalCompras / 3;

        // Salida
        System.out.println("Cliente: " + nombre);
        System.out.println("Total compras: " + totalCompras);
        System.out.println("Promedio compras: " + promedioCompras);
        System.out.println("Cálculo Finalizado");
    }
}