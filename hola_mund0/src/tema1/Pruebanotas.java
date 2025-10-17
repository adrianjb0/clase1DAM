package tema1;

import java.util.Scanner;

public class Pruebanotas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		Double n1;
		
		System.out.println("Escria su nota");
		n1 = cs.nextDouble();
		
		if (n1>=0 && n1<5){
			System.out.println("Suspenso");
			}else if (n1>=5 && n1<7){
			System.out.println("Aprobado");
			}else if (n1>=7 && n1<9){
			System.out.println("Notable");
			}else if (n1>=9 && n1<=10){
			System.out.println("Sobresaliente");
			}else{
			System.out.println("Error");
			}

	}

}
