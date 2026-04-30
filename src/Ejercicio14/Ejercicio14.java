package Ejercicio14;

import java.util.Scanner;

public class Ejercicio14 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		double ingresado = ingreso();
		calculo(ingresado);
	}

	public static double ingreso() {
		double monto = 0;
		System.out.println("Ingrese un monto: ");
		monto = entrada.nextFloat();
		return monto;
	}

	public static void calculo(double monto) {
		if (monto == 15000) {
			monto = entrada.nextDouble();
		}
	}
}
