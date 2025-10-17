package tema1;

import java.util.Scanner;

public class Javadouble {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner consola = new Scanner(System.in);
		
		double cafe;
		double tostada;
		double total;
		
		System.out.print("Precio del cafe: ");
		cafe = consola.nextDouble(); 
		System.out.print("Precio de la tostada: ");
		tostada = consola.nextDouble(); 
		total = cafe + tostada;
		System.out.println("La cuenta es "+ total + " euros");

	}

}
