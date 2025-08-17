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
public class EjercicioOcho {
    public static void precioFinal() {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el precio base del producto: ");
        double precioBase = Double.parseDouble(input.nextLine());

        System.out.print("Ingrese el impuesto en porcentaje (Ej: 10 para 10%): ");
        double impuesto = Double.parseDouble(input.nextLine()) / 100;

        System.out.print("Ingrese el descuento en porcentaje (Ej: 5 para 5%): ");
        double descuento = Double.parseDouble(input.nextLine()) / 100;

        double precioFinal = precioBase + (precioBase * impuesto) - (precioBase * descuento);

        System.out.println("El precio final del producto es: " + precioFinal);
    }
}
