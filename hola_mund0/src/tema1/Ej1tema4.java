package tema1;

import java.util.Scanner;


public class Ej1tema4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		int dia;
		String dial;
		
		System.out.print("dia de la semana en numero");
		dia = cs.nextInt(); 
		
		switch(dia) {
		case 1: dial = "programacion";
		break;
		case 2: dial = "sistemas";
		break;
		case 3: dial = "base de dato";
		break;
		case 4: dial = "sostenibilidad";
		break;
		case 5: dial = "programación";
		break;
		default: dial = "este dia no hay clase";
		break;

		}
		
		System.out.println("hoy toca a primera hora "+dial);

	}

}
