package Encapsulamento;

public class Radio implements InterRadio {
	private int vol;
	private boolean ligado;
	private double estacao;
	private String frequencia;

	@Override
	public void ligar() {
		// TODO Auto-generated method stub
		if (this.ligado==true)
			System.out.println("Erro!!! O rádio já está ligado");
		else
			this.ligado=true;	
	}

	@Override
	public void desligar() {
		// TODO Auto-generated method stub
		if (this.ligado==false)
			System.out.println("Erro!!O rádio já sestá desligado");
		else
			this.ligado=false;
		
	}

	@Override
	public void maisVol() {
		// TODO Auto-generated method stub
		if(this.ligado==false || this.vol==100)
			System.out.println("Verifique se o rádio está ligado ou o volume já está no máximo");
		else
			this.vol +=5;
	}

	@Override
	public void menosVol() {
		// TODO Auto-generated method stub
		if(this.ligado==false || this.vol==0)
			System.out.println("Erro!!! Verifique se o rádio está ligado ou o volume já está no mínimo");
		else
			this.vol-=5;
		
	}

	@Override
	public void trocarEstacao() {
		// TODO Auto-generated method stub
		if(this.ligado==false)
			System.out.println("Ligue o rádio");
		else
			this.estacao+=10;
		
	}

	@Override
	public void frequencia() {
		// TODO Auto-generated method stub
		if(this.frequencia=="AM")
			this.frequencia="FM";
		else
			this.frequencia="AM";
			System.out.println();
		
	}

	public int getVol() {
		return vol;
	}

	public boolean isLigado() {
		return ligado;
	}

	public double getEstacao() {
		return estacao;
	}

	public String getFrequencia() {
		return frequencia;
	}
		
}
