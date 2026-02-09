package Exerc_Calc;

public class Exercicio2 {
	public static void main(String[] args) {
	Calculadora calc1 = new Calculadora();
	
	int resp;
	resp=calc1.soma();
	System.out.println("O resultado da soma é: " + resp);
	System.out.println("O resultado da divisão é "+ calc1.divisao());
		
	}
}
