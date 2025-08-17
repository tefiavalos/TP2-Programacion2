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
public class EjercicioCinco {
     public static void sumaPares() {
        Scanner input = new Scanner(System.in);
        int suma = 0;
        int num;

        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            num = Integer.parseInt(input.nextLine());

            if (num % 2 == 0) suma += num;
        } while (num != 0);

        System.out.println("La suma de los números pares es: " + suma);
    }
}
