package tema1;

import java.util.Scanner;

public class Numerosstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner consola = new Scanner(System.in);
		
		String n1;
		String n2;

		System.out.print("Introduzca número 1: ");
		n1 = consola.nextLine(); 
		System.out.print("Introduzca número 2:: ");
		n2 = consola.nextLine(); 
		
		int n1e =Integer.parseInt(n1);
		int n2e= Integer.parseInt(n2);
	
		System.out.println(n1e*n2e);


	}

}
