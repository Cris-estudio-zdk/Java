package examen;

import java.util.Scanner;

public class ejercicio1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int contpos = 0, contneg = 0, contceros = 0;
		int i;

		System.out.println("CONTADOR DE NUMEROS POSITIVOS, NEGATIVOS Y CEROS");

		for (i = 1; i <= 10; i++) {

			System.out.println("Introduce un numero " + i + ": ");
			int num = sc.nextInt();
			if (num > 0)
				contpos++;
			else if (num < 0)
				contneg++;
			else
				contceros++;
		}

		System.out.println("Numeros positivos: " + contpos);
		System.out.println("Numeros negativos: " + contneg);
		System.out.println("Numeros de ceros:  " + contceros);
		
	sc.close();
	}
}
