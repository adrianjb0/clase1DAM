package prueba;

import java.util.Scanner;

public class Ej2exam1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1;
		int ind = 0;
		int sump = 0;
		int sumi = 0;
		int sumt = 0;
		int imp = 0;
		int p = 0 ;
		
		Scanner cs = new Scanner(System.in);
		
		do{System.out.println("Introduzca un número entero");
		n1 = cs.nextInt();
		ind++;
		if(n1%2==0) {
			System.out.println(n1+" es par");
			sump = sump + n1;
			sumt = sumt + n1;
			p++;
		}
		else {
			System.out.println(n1+" es impar");
			sumi = sumi + n1;
			sumt = sumt + n1;
			imp++;
		}
			
		}while(ind<=9);
		
		System.out.println("total numeros impares= "+imp);
		System.out.println("total numeros pares= "+p);
		System.out.println("Suma de todos los números= "+sumt);
		System.out.println("Suma de los números pares = "+sump);
		System.out.println("Suma de los números impares= "+sumi);
		cs.close();

	}

}
