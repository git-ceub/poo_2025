package revisao;

public class Digital extends Livro {
	
	public void valorLivro(double valor) {
		double valorDigital = valor * 0.9;
		System.out.println("O valor "
				+ "do livro é: " + valorDigital);
		super.valorLivro(10);
	}

}
