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
public class EjercicioDos {
        public static void mayorDeTres() {
        Scanner input = new Scanner(System.in);

        System.out.print("Ingrese el primer número: ");
        int num1 = Integer.parseInt(input.nextLine());

        System.out.print("Ingrese el segundo número: ");
        int num2 = Integer.parseInt(input.nextLine());

        System.out.print("Ingrese el tercer número: ");
        int num3 = Integer.parseInt(input.nextLine());

        int mayor = num1;

        if (num2 > mayor) mayor = num2;
        if (num3 > mayor) mayor = num3;

        System.out.println("El mayor es: " + mayor);
    }
    public static void main(String[] args) {
        mayorDeTres();
    }
}
