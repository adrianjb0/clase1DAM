package tema1;

import java.util.Scanner;

public class Precioiva {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner consola = new Scanner(System.in);
		
		double iva;
		double dinero;
		double total;
		
		System.out.print("Dinero gastado: ");
		dinero = consola.nextDouble(); 
		System.out.print("IVA que se le aplica: ");
		iva = consola.nextDouble(); 
		total = (dinero * iva)+ dinero;
		System.out.println("La cuenta es "+ (int)total + " euros");


	}

}
