package tema1;

import java.util.Scanner;

public class Ej3part2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);

		
		double n1 ;
		double area;
		double peri;
		
		System.out.print("número 1: ");
		n1= cs.nextDouble();
		
		area = n1*n1;
		peri = n1*4;
		
		cs.close();
		
		System.out.println("area es igual a: "+area+" perimetro es igual a: "+peri);


	}

}
