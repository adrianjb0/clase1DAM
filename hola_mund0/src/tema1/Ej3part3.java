package tema1;

import java.util.Scanner;

public class Ej3part3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		double n1,n2,n3,total;

		System.out.print("presupuesto: ");
		total= cs.nextDouble(); 
		
		n1= (total*0.40);
		n2= (total*0.30);
		n3= (total*0.30);

		
		System.out.println(" el presupuesto para ginecologia es "+n1);
		System.out.println(" el presupuesto para traumatologia es "+n2);
		System.out.println(" el presupuesto para pedriatria es "+n3);

	}

}
