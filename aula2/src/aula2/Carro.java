package aula2;

public class Carro {
	
	private String marca;
	private int ano;
	private String cor;
	private String modelo;
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getModelo() {
		return modelo.toUpperCase();
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}	
}
