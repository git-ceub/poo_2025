package aula7;

import java.util.ArrayList;

public class Biblioteca {
	
	private String nome;
	private ArrayList<Livro> livros = new ArrayList<>();
	
	public Biblioteca() {
	}
	
	public Biblioteca(ArrayList<Livro> livros) {
		this.livros = livros;
	}
	
	public void adicionarLivro(Livro livro) {
		this.livros.add(livro);
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public ArrayList<Livro> getLivros() {
		return livros;
	}
	public void setLivros(ArrayList<Livro> livros) {
		this.livros = livros;
	}
}
