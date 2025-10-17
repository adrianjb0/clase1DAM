package prueba;

import java.util.Scanner;

public class Ej1exam1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int ind;
		int n1;
		int insu;
		int su;
		int bie;
		int not;
		int sob;
		
		insu = 0;
		su = 0;
		bie = 0;
		not = 0;
		sob = 0;
		
		Scanner cs = new Scanner(System.in);
		
		for(ind=1;ind<=10;ind++) {
			System.out.println("Introduzca la nota de un alumno valor entre 0 y 10");
			n1 = cs.nextInt();
			while(n1<0) {
				System.out.println("Nota incorrecta escriba un valor entre 0 y 10");
				n1 = cs.nextInt();
			}
		switch(n1) {
		case 0 : {System.out.println("alumno número: "+ ind +" Insuficiente");
		++insu;}
			break;
		case 1 : {System.out.println("alumno número: "+ ind +" Insuficiente");
		++insu;}
			break;
		case 2 : {System.out.println("alumno número: "+ ind +" Insuficiente");
		++insu;}
			break;
		case 3 : {System.out.println("alumno número: "+ ind +" Insuficiente");
		++insu;}
			break;
		case 4 : {System.out.println("alumno número: "+ ind +" Insuficiente");
		++insu;}
			break;
		case 5 : {System.out.println("alumno número: "+ ind +" Suficiente");
		++su;}
			break;
		case 6 : {System.out.println("alumno número: "+ ind +" Bien");
		++bie;}
			break;
		case 7 : {System.out.println("alumno número: "+ ind +" Notable");
		++not;}
			break;
		case 8 : {System.out.println("alumno número:"+ ind +" Notable");
		++not;}
			break;
		case 9 : {System.out.println("alumno número: "+ ind +" Sobresaliente");
		++sob;}
			break;
		case 10 : {System.out.println("alumno número: "+ ind +" Sobresaliente");
		++sob;}
			break;
		default : System.out.println("error");
		
			}

		}
		System.out.println("El número de alumnos suspensos con insuficiente son = " +insu);
		System.out.println("El número de alumnos aprobados con suficiente son = " +su);
		System.out.println("El número de alumnos aprobados con bien son = " +bie);
		System.out.println("El número de alumnos aprobados con notable son = " +not);
		System.out.println("El número de alumnos aprobados con sobresaliente son = " +sob);
		cs.close();
	}

}
