package Introducao;

public class Caneta {
	
	// Caracteristicas => Atributos
	private String cor ;
	private double ponta;
	private int carga;
	private boolean tampada;
	
	
	//Método Construtor -  não retorna nada, só constroi e o nome deve ter o mesmo nome da classe
	//Metodo construtor, tem sistuações que vão ser padrão, qdo o usuario for personalizar eu crio valores na assinatura
	public Caneta(String cor, double ponta) {
		this.carga=100;
		this.tampada=true;
		this.cor=cor;
		this.ponta=ponta;
		
	}
	
	
	
	
	// Comportamento => Métodos
	
	public void tampar () {
		if(this.tampada== true)
			System.out.println("Erro...A caneta já está tampada");
		else
			this.tampada=true;
		
	}
	public void destampar() {
		if(this.tampada==false)
			System.out.println("Erro...A caneta já destampada");
		else
			this.tampada=false;
	}
	
	public void escrever() {
		if(this.tampada==true)
			System.out.println("Erro...A caneta está tampada");
		else if(this.carga==0)
			System.out.println("Erro....Não há carga na caneta");
		else
		{
			System.out.println("Escrevendo......");
			this.carga-=5;
		}
	}
	
	public void estado() {
		System.out.println("Cor: "+ this.cor);
		System.out.println("Ponta: " + this.ponta);
		System.out.println("Tampada?: " + this.tampada);
		System.out.println("Carga: " + this.carga+"%");
		
	}


	public double getPonta() {
		return ponta;
	}




	public void setPonta(double ponta) {
		this.ponta = ponta;
	}




	public int getCarga() {
		return carga;
	}




	public void setCarga(int carga) {
		if(carga >100)
			carga = 100;
		if (carga <this.carga)
			carga= this.carga;
		this.carga = carga;
	}




	public String getCor() {
		return cor;
	}




	public boolean isTampada() {
		return tampada;
	}
	
	

}
