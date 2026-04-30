package Ejercicio15;

import java.util.Scanner;

public class Ejercicio15 {
	static Scanner entrada = new Scanner(System.in);
	double promedio = 0;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		float nota1 = ingreso();
		float nota2 = ingreso();
		float nota3 = ingreso();
		float prom = calculo(nota1, nota2, nota3);
		logica(prom);
		salida(prom, logica(prom) );

		

	}

	private static void salida(float promedio, String estAprob) {
		// TODO Auto-generated method stub
System.out.println("Estado: "+ estAprob);
	}

	private static String logica(float promedio) {
		// TODO Auto-generated method stub
		String estadoApro;
		if (promedio >= 6) {
			estadoApro = "Aprobado";

		} else {

			estadoApro = "Desaprobado";

		}
		return estadoApro;
	}

	private static float calculo(float n1, float n2, float n3) {
		// TODO Auto-generated method stub
		float suma = n1 + n2 + n3;
		float promedio = suma / 3;
		System.out.println("Promedio: "+ promedio);
		return promedio;

	}

	private static float ingreso() {
		System.out.println("Ingrese su nota: ");
		float nota = entrada.nextFloat();

		return nota;

	}

}
