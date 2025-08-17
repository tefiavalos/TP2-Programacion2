/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp2_programacion2;

import java.util.Scanner;

/**
 *
 * @author emlav
 */
public class Tp2_Programacion2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Verificación de Año Bisiesto");
            System.out.println("2. Determinar el Mayor de Tres Números");
            System.out.println("3. Clasificación de Edad");
            System.out.println("4. Calculadora de Descuento");
            System.out.println("5. Suma de Números Pares");
            System.out.println("6. Contador de Positivos, Negativos y Ceros");
            System.out.println("7. Validación de Nota entre 0 y 10");
            System.out.println("8. Precio Final con Impuesto y Descuento");
            System.out.println("9. Costo de Envío y Total de Compra");
            System.out.println("10. Actualización de Stock");
            System.out.println("11. Descuento Especial (Variable Global)");
            System.out.println("12. Array de Precios y Modificación");
            System.out.println("13. Impresión Recursiva de Arrays");
            System.out.println("0. Salir");
            System.out.print("Ingrese una opción: ");
            opcion = input.nextInt();

            switch (opcion) {
                case 1 -> EjercicioUno.verificarBisiesto();
                case 2 -> EjercicioDos.mayorDeTres();
                case 3 -> EjercicioTres.clasificarEdad();
                case 4 -> EjercicioCuatro.calculadoraDescuento();
                case 5 -> EjercicioCinco.sumaPares();
                case 6 -> EjercicioSeis.contarNumeros();
                case 7 -> EjercicioSiete.validarNota();
                case 8 -> EjercicioOcho.precioFinal();
                case 9 -> EjercicioNueve.totalCompra();
                case 10 -> EjercicioDiez.actualizarStock();
                case 11 -> EjercicioOnce.descuentoEspecial();
                case 12 -> EjercicioDoce.arrayPrecios();
                case 13 -> EjercicioTrece.arrayRecursivo();
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 0);

        input.close();
    }
}
