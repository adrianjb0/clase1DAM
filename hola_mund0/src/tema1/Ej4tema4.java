package tema1;

import java.util.Scanner;

public class Ej4tema4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		int n1;
		int n3;
		
		System.out.println("hora sin minutos");
		n1 = cs.nextInt();
		
		if (n1<=40){
			n3 = n1*12;
			System.out.println(n3);
			}else if (n1>40){
			n3 = (n1-40)*16+480;
			System.out.println(n3);
			}else{
			System.out.println("Error");
			}
		cs.close();

	}

}
