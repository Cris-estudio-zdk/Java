package Array;

import java.util.Iterator;
import java.util.Scanner;

//introduce los sueldos de 10 trabaj
//tenemos un array de string con los 10 nombres de los trabaj
//arrays paralelos 
public class sueldos {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String[] nombresTrabajadores = { "Jose", "Raul", "Pedro", "Manuel", "Ana", "Lucero", "Cristhian", "Cecilia",
				"Matilda", "Maria" };
		double[] sueldos = new double[10];
		double sumaTotal = 0;
		for (int i = 0; i < sueldos.length; i++) {

			System.out.print("Sueldo de " + nombresTrabajadores[i] + ": ");
			sueldos[i] = sc.nextDouble();
		}

		for (int i = 0; i < sueldos.length; i++) {
			sumaTotal += sueldos[i];
		}

		System.out.println("La suma total es de sueldos es: " + sumaTotal);
		System.out.println("La media de sueldos es: " + sumaTotal / sueldos.length);
	}
}
