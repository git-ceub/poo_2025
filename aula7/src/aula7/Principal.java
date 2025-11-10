package aula7;

public class Principal {
	
	public static void main(String[] args) {
		
		Livro l1 = new Livro();
		l1.setAno(2023);
		l1.setAutor("Presman");
		l1.setTitulo("Engenharia de Software");
		
		Livro l2 = new Livro();
		l2.setAno(2023);
		l2.setAutor("Tanembaum");
		l2.setTitulo("Banco de dados II");
		
		Biblioteca b1 = new Biblioteca();
		b1.setNome("Biblioteca do Ceub");
		b1.adicionarLivro(l1);
		b1.adicionarLivro(l2);
		
		System.out.println(b1.getNome());
		
		for (Livro livro : b1.getLivros()) {
			System.out.println(livro.getAutor());
		}
		
	}
}
