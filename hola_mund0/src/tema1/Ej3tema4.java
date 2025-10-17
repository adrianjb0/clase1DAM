package tema1;

import java.util.Scanner;

public class Ej3tema4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner cs = new Scanner(System.in);
		
		int dia;
		String dial;
		
		System.out.print("dia de la semana en numero");
		dia = cs.nextInt(); 
		
		switch(dia) {
		case 1: dial = "Lunes";
		break;
		case 2: dial = "Martes";
		break;
		case 3: dial = "Miercoles";
		break;
		case 4: dial = "Jueves";
		break;
		case 5: dial = "Viernes";
		break;
		case 6: dial = "Sabado";
		break;
		case 7: dial = "Domingo";
		break;
		default: dial = "este dia no es un dia de la semana";

		}
		
		System.out.println("hoy es "+dial);

	}

}
