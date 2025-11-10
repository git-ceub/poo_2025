package revisao;

public class Biblioteca {
	
	private String nome;
	private Livro livro;
	
	public Biblioteca(String nome) {
		this.nome = nome;
	}
	
	public void emprestarLivro() {
		System.out.println("Empréstimo realizado sem prazo de devolução");
	}
	
	public void emprestarLivro(int dias) {
		System.out.println("Empréstimo de " + dias + " dias");
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public Livro getLivro() {
		return livro;
	}
	public void setLivro(Livro livro) {
		this.livro = livro;
	}
	
}
