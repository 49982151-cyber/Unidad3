package Ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {
		// TODO Auto-generated method s
		double ingresado = ingresarNumero();

		calculo( ingresado  );
		// tambien puedo hacer esto: calculo( ingresarNumero()  );
	}

	private static double ingresarNumero() {

		System.out.println("Ingrese un numero decimal: ");
		double numIngresado = entrada.nextFloat();

		return numIngresado;
	}

	private static void calculo(double numIngresado ) {

		System.out.println();
		int numeroEntero = 0;
		numeroEntero = (int) numIngresado;

		double decimalObtenido = numIngresado - numeroEntero;
		System.out.println("numero: " + decimalObtenido);

	}

}
