package ejerciciosPseint;

import java.util.Scanner;

public class ejercicio1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double areaCuadrado, areaRectangulo, areaCirculo;
		int perimetroCuadrado, perimetroRectangulo, perimetroCirculo;

		System.out.println("Introduce un valor del lado (L) del cuadrado: ");
		int ladoCuadrado = sc.nextInt();

		areaCuadrado = ladoCuadrado * ladoCuadrado;
		perimetroCuadrado = ladoCuadrado * 4;

		System.out.println("Area del cuadrado: " + areaCuadrado);
		System.out.println("Perimetro del cuadrado: " + perimetroCuadrado);

		System.out.println("Introduce un valor de la base (B) del rectangulo: ");
		int baseRectangulo = sc.nextInt();

		System.out.println("Introduce un valor de la altura (h) del rectangulo: ");
		int alturaRectangulo = sc.nextInt();

		areaRectangulo = baseRectangulo * alturaRectangulo;
		perimetroRectangulo = (baseRectangulo + alturaRectangulo) * 2;
		
		System.out.println("Area del rectangulo: " + areaRectangulo);
		System.out.println("Perimetro del rectangulo: " + perimetroRectangulo);

		System.out.println("Introduce el valor del radio (r) del circulo: ");
		int radio = sc.nextInt();

		areaCirculo = Math.PI * (radio * radio);
		perimetroCirculo = radio * 2;
		
		System.out.println("Area del circulo: " + areaCirculo);
		System.out.println("Perimetro del circulo: " + perimetroCirculo);
	}

}
