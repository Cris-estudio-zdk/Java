package ejerciciosPseint;

import java.util.Scanner;

public class ejercicio2 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Introduce un numero: ");
		int valor = sc.nextInt();

		if (valor == 0) {
			System.out.println("El numero es 0");
		} else {
			System.out.println("El numero no es 0");
		}

		if (valor < 0) {
			System.out.println("El numero es positivo");
		} else {
			System.out.println("El numero es negativo");
		}

		if (valor % 2 == 0) {
			System.out.println("El numero es par");
		} else {
			System.out.println("El numero es impar");
		}

		if (valor % 5 == 0) {
			System.out.println("El numero es multiplo de 5");
		} else {
			System.out.println("El numero no es multiplo de 5");
		}

		if (valor % 3 == 0) {
			System.out.println("El numero es divisible entre 3");
		} else {
			System.out.println("El numero no es divisible entre 3");
		}

		if (valor % 1 == 0 && valor % valor == 0) {
			System.out.println("El numero es primo");
		} else {
			System.out.println("El numero no es primo");
		}
		
		
	}
}
