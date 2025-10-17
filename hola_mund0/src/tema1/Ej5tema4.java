package tema1;

import java.util.Scanner;

public class Ej5tema4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		Double n1;
		Double n2;
		Double n3;
		
		System.out.println("tus tres notas");
		n1 = cs.nextDouble();
		
		if (n1>24 || n1<0){
			System.out.println("Error");
			}else if (n1>=6 && n1<=12){
			System.out.println("Buenos dias");
			}else if (n1>=13 && n1<=20){
			System.out.println("Buenas tardes");
			}else if (n1<=5 || n1>21){
			System.out.println("Buenas noches");
			}else{
			System.out.println("Error");
			}

		cs.close();

	}

}
