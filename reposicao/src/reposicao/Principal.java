package reposicao;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class Principal {
	
	// Crie uma função que receba um ArrayList de strings e retorne o 
	// número de ocorrências de uma string específica na lista.
	
	public static void main(String[] args) {
		
		ArrayList<String> palavras = new ArrayList<>();
		palavras.add("teste");
		palavras.add("teclado");
		palavras.add("maria");
		palavras.add("joão");
		palavras.add("josé");
		palavras.add("teclado");
		palavras.add("sistema");
		palavras.add("carro");
		palavras.add("computador");
		palavras.add("teclado");
		
		String pesquisa = JOptionPane.showInputDialog("Informe a palavra");
		
		int quantidade = 0;
		for (String palavra : palavras) {
			if(pesquisa.equals(palavra)) {
				quantidade++;
			}
		}
		System.out.println("A palavra " + pesquisa 
				+ " foi encontrada " + quantidade + " vez(es)");
	}

}
