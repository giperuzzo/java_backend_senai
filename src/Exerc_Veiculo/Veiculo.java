package Exerc_Veiculo;

public interface Veiculo {
	public abstract void ligar();
	public abstract void desligar();
	public abstract void acelerar(int a);
	public abstract void freiar(int f);
	public abstract void embreagem();
	public abstract void trocarMarcha(int m);
	public abstract void estado();
}
