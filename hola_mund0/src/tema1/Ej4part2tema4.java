package tema1;

import java.util.Scanner;

public class Ej4part2tema4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		int n1;
		int n2;
		n1=4568;
		int indice = 0;
		do{
		System.out.println("Escribe un codigo de 4 digitos");
		n2 = cs.nextInt(); 
		if (n1==n2){
			System.out.println("El codigo es correcto");
			indice = 3;
			}else{
			System.out.println("el codigo es incorrecto");
			}
		indice ++;
		} while(indice <= 3);
		

		cs.close();
		

	}

}
