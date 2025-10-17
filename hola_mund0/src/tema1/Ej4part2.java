package tema1;

import java.util.Scanner;

public class Ej4part2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);

		double n1;
		double total;
	
		
		System.out.print("dinero ingresado: ");
		n1= cs.nextDouble();
		

		
		total = (n1*0.06)+n1;
	
		cs.close();
		
		System.out.println("tu dinero despues de un año es: "+total);

	}

}
