package tema1;

import java.util.Scanner;

public class Ej1part2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		int n1;
		int n2;
		int n3;
		double total;
		
		System.out.print("número 1: ");
		n1= cs.nextInt(); 
		System.out.print("número 2: ");
		n2= cs.nextInt(); 
		System.out.print("número 3: ");
		n3= cs.nextInt(); 
		
		cs.close();
		
		total= (double)(n1+n2+n3)/3;
		System.out.println(total);

	}

}
