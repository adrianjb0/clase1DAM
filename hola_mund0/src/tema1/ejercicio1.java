package tema1;

public class ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 144;
		int y = 999;
		int suma ;
		int mult ;
		int rest ;
		double div ;
		String frase = "La suma de las dos variables es: ";
		String frase1 = "La resta de las dos variables es: ";
		String frase2 = "La multiplicación de las dos variables es: ";
		String frase3 = "La división de las dos variables es: ";
			
		suma = x+y;
		mult = x*y;
		rest = x-y;
		div = (double)x/y;
		
		System.out.println(y);
		System.out.println(x);
		System.out.println(suma);
		System.out.println(rest);
		System.out.println(mult);
		System.out.println(div);
		
		System.out.println(frase+suma);
		System.out.println(frase1+rest);
		System.out.println(frase2+mult);
		System.out.println(frase3+div);

	}

}
