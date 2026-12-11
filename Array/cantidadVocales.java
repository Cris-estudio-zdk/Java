package Array;

import java.util.Scanner;

//define un array de char de 20 posiciones (cajitas) 
//y el nombre 'letras', 
//contar las vocales que se han introducido 
//en el array 'a, e , i, o, u' 
public class cantidadVocales {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		char[] letras = new char[20];
		int contador = 0;

		System.out.println("Introduce letras (limite: 20): ");
		for (int i = 0; i < letras.length; i++) {
			System.out.print("letra " + (i + 1) + ": ");
			letras[i] = sc.next().charAt(0);

			if (letras[i] == 'a' || letras[i] == 'e' || letras[i] == 'i' || letras[i] == 'o' || letras[i] == 'u')
				contador++;

		}
		System.out.println("Numero de vocales: " + contador);
	}
}