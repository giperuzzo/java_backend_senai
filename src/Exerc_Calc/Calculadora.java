package Exerc_Calc;

public class Calculadora {
	public int soma() {
		int n1=5, n2 = 10;
		return n1+n2;
	}
	public int soma(int x, int y) {
		return x+y;
	}
	public double soma(int x, double y) {
		return x+y;
	}
	public double soma(double x, double y) {
		return x+y;
	}
	
	//subtraçao
	public int subtracao() {
		int n1=6, n2=5;
		return n1-n2;
	}
	public double subtracao(double x,double y) {
		return x-y;
	}
	public double subtracao(int x, double y) {
		return x-y;
	}
	public double subtracao(double x, int y) {
		return x-y;
	}
	
	//multiplicacao
	
	public int multiplica() {
		int n1=6,n2=2;
		return n1*n2;
	}
	public int multiplica(int x, int y) {
		return x*y;
	}
	public double multiplica(double x, double y) {
		return x*y;
	}
	public double multiplica(int x, double y) {
		return x*y;
	}
	
	//divisão
	
	public int divisao () {
		int n1=6,n2=2;
		return n1/n2;
	}
	public int divisao(int x, int y) {
		if ( x <=0 )
			System.out.println("O primeiro numero não pode ser igual ou menor que zero");
		else
			 return x/y;
	}
	public double divisao(double x, double y) {
		if (x <=0 )
			System.out.println("O primeiro numero não pode ser igual ou menor que zero");
		else
			return x/y;
	}
	public double divisao(int x, double y) {
		if ( x <=0 )
		System.out.println("O primeiro numero não pode ser igual ou menor que zero");
		else
			return x/y;		
	}
	
}
