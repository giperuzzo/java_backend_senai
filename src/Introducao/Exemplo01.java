package Introducao;

public class Exemplo01 {

	public static void main(String[] args) {
		Caneta bic = new Caneta("Preta", 0.5);
		Caneta montblanc = new Caneta("Azul", 0.75);
		System.out.println("Caneta bic");
		//usando o metodo get
		System.out.println("A ponta da caneta bic é : " + bic.getPonta());
		//usando get para mostrar uma alteração
		double x = bic.getPonta();
		x+=5;
		System.out.println(x);

		
		System.out.println("Caneta montblanc");
		montblanc.destampar();
		montblanc.escrever();
		//usando o metodo set
		montblanc.setCarga(50);
		montblanc.estado();
		
		
		
		
	}

}
