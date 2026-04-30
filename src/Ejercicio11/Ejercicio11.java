package Ejercicio11;

import java.util.Scanner;

public class Ejercicio11 {

	static int verSaldo = 0;
	static int depositarDinero = 0;
	static int opciones = 0;
	static int retirarDinero = 0;
	static int dinero = 0;
	static int saldoglobal = 0;
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Solo llamamos al menú, él se encarga del resto
		MostrarMenu();
		do {

			System.out.println("\n--- Bienvenido! ---");
			System.out.println("Elija una opción ");
			System.out.println("1. Ver saldo actual");
			System.out.println("2. Depositar dinero");
			System.out.println("3. Retirar dinero");
			System.out.println("4. Salir ");
			opciones = entrada.nextInt();

			switch (opciones) {
			case 1:
				verSaldo();
				break;
			case 2:
				depositarDinero();
				break;
			case 3:
				retirarDinero();
				break;
			case 4:
				System.out.println("Saliendo....");
			default:
				System.out.println("Opción no válida.");
				break;
			}
		} while (opciones != 4); // Cierre correcto del do-while
	}

	private static void retirarDinero() {
		// TODO Auto-generated method stub
		System.out.println("Retire el monto que desee: ");
		retirarDinero = entrada.nextInt();
			
		while (depositarDinero < 0) {
			System.err.println("Error no puedo haber saldo negtivo");
			
		}
		
		saldoglobal = saldoglobal - retirarDinero ; 
	}

	private static void depositarDinero() {
		// TODO Auto-generated method stub

		System.out.println("Deposite dinero: ");
		depositarDinero = entrada.nextInt();
		while (depositarDinero < 0) {
			System.err.println("Error no puedo haber saldo negtivo");
			depositarDinero = entrada.nextInt();
		}
		saldoglobal = saldoglobal + depositarDinero; 
		
	}

	private static void MostrarMenu() {

	}

	private static void verSaldo() {
		// TODO Auto-generated method stub
		System.out.println("su saldo actual es: " + saldoglobal);

	}

}
