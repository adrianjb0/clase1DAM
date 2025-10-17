package tema1;

import java.util.Scanner;

public class Pruebaedad {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		int n1,n2;
		
		n2= 18;
		
		System.out.println("Escria su edad");
		n1 = cs.nextInt();
		
		cs.close();
		
		String t= n1>=n2? "es mayor de edad":"es menor de edad";
		
		System.out.println(t);
		
		


	}

}
