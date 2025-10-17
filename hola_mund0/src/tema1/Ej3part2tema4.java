package tema1;

import java.util.Scanner;

public class Ej3part2tema4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		double n1;
		
		int indice;
		for (indice =0 ; indice <=10 ; indice++){
			System.out.print("escriba un numero");
			n1= cs.nextDouble();
			if (n1<0){
				System.out.println(n1+" es un numero negativo");
				}else{
				System.out.println(n1+" es un numero positivo");
				}

			}
		}

	}
