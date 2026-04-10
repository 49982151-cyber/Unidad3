package Ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {
    static int puntaje = 0;
    static int puntajeMaximo = 0;
    static int opciones = 0;
    static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        // Solo llamamos al menú, él se encarga del resto
        MostrarMenu();
    }

    private static void MostrarMenu() {
        do {
            System.out.println("\n--- Bienvenido! ---");
            System.out.println("1. Registre su puntaje");
            System.out.println("2. Ver mejor puntaje");
            System.out.println("3. Salir");
            System.out.print("Elija una opción: ");
            opciones = entrada.nextInt();

            switch (opciones) {
                case 1:
                    RegistrarPuntaje();
                    break;
                case 2:
                    MostrarMejorPuntaje();
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        } while (opciones != 3); // Cierre correcto del do-while
    }

    private static void RegistrarPuntaje() {
        System.out.print("Ingrese su puntaje (0-500): ");
        puntaje = entrada.nextInt();
        
        // Validamos el ingreso inmediatamente
        ValidarIngreso();

        if (puntaje > puntajeMaximo) {
            puntajeMaximo = puntaje;
            System.out.println("¡Nuevo récord!");
        }
    }

    private static void ValidarIngreso() {
        while (puntaje < 0 || puntaje > 500) {
            System.out.println("Puntaje incorrecto. Vuelva a ingresarlo: ");
            puntaje = entrada.nextInt();
        }
    }

    private static void MostrarMejorPuntaje() {
        System.out.println("El mejor puntaje es: " + puntajeMaximo);
    }
}
