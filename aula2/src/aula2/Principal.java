package aula2;

public class Principal {
	
	public static void main(String[] args) {
		
		Carro nivus = new Carro();
		nivus.setMarca("VW");
		nivus.setAno(2025);
		nivus.setModelo("Nivus Hatch");
		nivus.setCor("Cinza");
		
		System.out.println(nivus.getModelo() 
				     + " - " + nivus.getCor());
		
		Carro pulse = new Carro();
		pulse.setAno(2024);
		pulse.setCor("Preto");
		pulse.setMarca("Fiat");
		pulse.setModelo("Pulse Abarth");
		
		System.out.println(pulse.getModelo()
			     + " - " + pulse.getCor());	
	}
}
