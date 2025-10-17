package tema1;

import java.util.Scanner;

public class Ej2part3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		double n1;
		double n2;
		double n3;
		double totalh;
		double totalf;
		
		System.out.print("total personas grupo: ");
		n1= cs.nextDouble(); 
		System.out.print("numero mujeres: ");
		n2= cs.nextDouble();  
		System.out.print("numero hombres: ");
		n3= cs.nextDouble();
		cs.close();
		
		System.out.println("hay un total de: "+n1+" de personas en clase");
		System.out.println("numero de mujeres en clase: "+n2);
		System.out.println("numero de hombres en clase: "+n3);
		
		totalh= (n3/n1);
		totalf= (n2/n1);

		
		System.out.println(" el porcentaje de mujeres es "+totalf*100+"%");
		System.out.println(" el porcentaje de hombres es "+totalh*100+"%");


	}

}
