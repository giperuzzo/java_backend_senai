package Polimorfismo;

public class Sobrecarga {
	public int soma() {
		int n1=5, n2=10;
		return n1+n2;
	}
	public int soma(int x) {
		int n1=5;
		return n1+x;
	}
	public int soma(int x, int y) {
		return x+y;
	}
	public double soma(double x, int y) {
		return x+y;
	}
	public double soma(int x, double y) {
		return x+y;
	}
		
}
