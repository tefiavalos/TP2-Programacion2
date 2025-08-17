/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp2_programacion2;

import java.util.Scanner;

/**
 *
 * @author emlav
 */
public class EjercicioDiez {
    public static void actualizarStock() {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = Integer.parseInt(input.nextLine());

        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = Integer.parseInt(input.nextLine());

        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = Integer.parseInt(input.nextLine());

        int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;

        System.out.println("El nuevo stock del producto es: " + nuevoStock);
    }
}
