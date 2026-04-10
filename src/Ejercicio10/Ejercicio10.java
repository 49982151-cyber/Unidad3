package Ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {
	static Scanner entrada = new Scanner(System.in);
static String  nombredelProducto ;
static double precio;	
public static void main(String[] args) {
		// TODO Auto-generated method stub

		imprimirEtiqueta();
		pedirDatos();
	
	

	
	
	}

	private static void pedirDatos() {
		// TODO Auto-generated method stub
		System.out.println("Ingrese el nombre del producto: ");
	System.out.println("Ingrese el precio: ");
	while (precio>0) {
		System.err.println("Error no puedo no haber productos");
	}
	while (nombredelProducto.isBlank()) {
		System.err.println("Error: El nombre no puede quedar vacío. Inténtelo de nuevo:");
		nombredelProducto = entrada.nextLine();
	}
	}

	private static void imprimirEtiqueta() {
		// TODO Auto-generated method stub
		System.out.println("Producto: " + nombredelProducto);
		System.out.println("Precio: " + precio);
	}
	}


