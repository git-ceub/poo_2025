package aula5;
import java.util.ArrayList;

public class Principal {
	
	public static void main(String[] args) {
		ArrayList<Integer> lista1 = new ArrayList<Integer>();
		lista1.add(10);
		lista1.add(20);
		lista1.add(30);
		lista1.add(11);
		lista1.add(20);
		lista1.add(31);
		
		System.out.println(limparListas(lista1));
	}

	private static ArrayList<Integer> limparListas(ArrayList<Integer> lista1) {
		
		ArrayList<Integer> resultado = new ArrayList<Integer>();
		
		for (Integer numero : lista1) {
			if(numero % 2 != 0) {
				resultado.add(numero);
			}
		}
		return resultado;
	}
	
}
