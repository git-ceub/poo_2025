package aula4;

public class Moto extends Automovel {
	
	private boolean cabineFechada;
	
	public void ligar() {
		System.out.println("Moto ligada");
	}

	public boolean isCabineFechada() {
		return cabineFechada;
	}

	public void setCabineFechada(boolean cabineFechada) {
		this.cabineFechada = cabineFechada;
	}
	
}
