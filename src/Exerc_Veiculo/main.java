package Exerc_Veiculo;

public class main {

	public static void main(String[] args) {
		Carro carro1 = new Carro();
		
		carro1.ligar();
		carro1.embreagem();
		carro1.acelerar(50);
		carro1.trocarMarcha(5);
		carro1.freiar(20);
		carro1.estado();
		
		Moto moto1 = new Moto();
		
		moto1.ligar();
		moto1.embreagem();
		moto1.acelerar(50);
		moto1.trocarMarcha(5);
		moto1.freiar(30);
		moto1.estado();

	}

}
