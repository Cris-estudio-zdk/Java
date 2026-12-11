package examen;

import java.util.Scanner;

public class ejercicio2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		double media;
		double suma = 0;
		double nota;
		int alumnos = 0;

		System.out.println("Introduce una nota, (-1) para terminar: ");
		nota = sc.nextInt();

		while (nota != -1) {

			suma += nota;
			System.out.println("Introduce una nota, (-1) para terminar: ");
			nota = sc.nextInt();
			alumnos++;
		}

		media = suma / alumnos;
		System.out.println("Resultado de la media de los alumnos: " + media);
		System.out.println("Total de alumnos" + alumnos);
	}

}
