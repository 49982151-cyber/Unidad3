package Ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {
	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {

		String frase = ingresada();
		contarVocales(frase);
	}

	private static String ingresada() {
		System.out.println("Ingrese una oracion: ");
		String oracion = entrada.next();
		return oracion;
	}

	private static void contarVocales(String oracion) {
		int cantidadCaracteres = 0;
		

		int cantidadCaracteres1 = oracion.length();
		int sumaVocales = 0;
		for (int i = 0; i < cantidadCaracteres1; i++) {
			if (oracion.charAt(i) == 'a' || oracion.charAt(i) == 'e' || oracion.charAt(i) == 'i'
					|| oracion.charAt(i) == 'o' || oracion.charAt(i) == 'u')

				sumaVocales++;

		}
		System.out.println("La cantidad de vocales es: " + sumaVocales);
	}

}