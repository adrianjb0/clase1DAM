package tema1;

import java.util.Scanner;

public class Ej1part3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		double n1;
		double n2;
		double n3;
		double n4;
		double n5;
		double totaln;
		double total;
		
		System.out.print("nota 1: ");
		n1= cs.nextDouble(); 
		System.out.print("nota 2: ");
		n2= cs.nextDouble();  
		System.out.print("nota 3: ");
		n3= cs.nextDouble(); 
		System.out.print("nota examen: ");
		n4= cs.nextDouble(); 
		System.out.print("nota trabajo: ");
		n5= cs.nextDouble(); 

		cs.close();
		
		System.out.println("la nota de los examenes es de: "+n1+" "+n2+" "+n3);
		System.out.println("la nota de examen es de: "+n4);
		System.out.println("la nota de trabajo es de: "+n5);
		
		totaln= (((n1+n2+n3)/3)*0.55);
		n4 = n4*0.30;
		n5 = n4*0.15;
		total= totaln+n4+n5;
		
		System.out.printf("la nota de final es de %.2f",total);

	}

}
