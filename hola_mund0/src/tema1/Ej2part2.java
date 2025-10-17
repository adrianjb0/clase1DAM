package tema1;

import java.util.Scanner;

public class Ej2part2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		double n1;
		double n2;
		double n3;
		double total;
		
		System.out.print("número 1: ");
		n1= cs.nextDouble(); 
		System.out.print("número 2: ");
		n2= cs.nextDouble();  
		System.out.print("número 3: ");
		n3= cs.nextDouble(); 
		
		cs.close();
		
		total= (n1+n2+n3)/3;
		System.out.println(total);

	}

}
