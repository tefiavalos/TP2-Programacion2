/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp2_programacion2;

/**
 *
 * @author emlav
 */
public class EjercicioTrece {
    public static void arrayRecursivo() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        imprimirRecursivo(precios, 0);

        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");
        imprimirRecursivo(precios, 0);
    }

    private static void imprimirRecursivo(double[] arr, int index) {
        if (index >= arr.length) return;
        System.out.println("Precio: $" + arr[index]);
        imprimirRecursivo(arr, index + 1);
    }   
}
