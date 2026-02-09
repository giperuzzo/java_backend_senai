package Exerc_Veiculo;

public class Moto implements Veiculo{

	private int velocidade;
	private boolean estado;
	private int marcha;
	private boolean embreagem;
	private int valorMarcha = 5;
	
	
	
	public int getVelocidade() {
		return velocidade;
	}

	public boolean isEstado() {
		return estado;
	}

	public int getMarcha() {
		return marcha;
	}

	public boolean isEmbreagem() {
		return embreagem;
	}

	public int getValorMarcha() {
		return valorMarcha;
	}

	@Override
	public void ligar() {
		if(this.estado == true)
			System.out.println("A moto já está ligada!");
		else
			this.estado = true;
	}

	@Override
	public void desligar() {
		if(this.estado == false)
			System.out.println("A moto já está desligada!");
		else
			this.estado = false;
		
	}

	@Override
	public void acelerar(int km) {
		if(this.estado == false)
			System.out.println("A moto precisa estar ligada!");
		else
			this.velocidade += km;
		
	}

	@Override
	public void freiar(int freio) {
		if (this.estado == false)
			System.out.println("A moto já está parado e desligada");
		else if (this.velocidade == 0)
			System.out.println("A moto já está parada");
		else if (this.velocidade - freio < 0)
			this.velocidade = 0;
		else
			this.velocidade -= freio;
		
	}

	@Override
	public void embreagem() {
		if(this.embreagem == true)
			System.out.println("Embreagem já está ativa");
		else
			this.embreagem = true;
		
	}

	@Override
	public void trocarMarcha(int valorMarcha_) {
		if (this.embreagem == false)
			System.out.println("Pise na embreagem primeiro");
		else if (valorMarcha_ > 5 || valorMarcha_ < 0)
			System.out.println("Marcha invalida");
		else
			this.marcha = valorMarcha_;
		
	}
	
	@Override
	public void estado() {
		System.out.println("Estado: "+ this.estado);
		System.out.println("Embreagem: "+ this.embreagem);
		System.out.println("Velocidade: "+ this.velocidade);
		System.out.println("Marcha: "+ this.marcha);
	}
	
	
}
