package Polimorfismo;

public class Exemplo01 {

	public static void main(String[] args) {
		Sobrecarga calc = new Sobrecarga();
				
		int resp;
		
		resp=calc.soma();
		System.out.println("O resultado da soma é: " + resp);
		System.out.println("O resultado da segunda soma é " + calc.soma(8));
		System.out.println("O resultado da terceira soma é " + calc.soma(7, 10));
		System.out.println("O resultado da segunda soma é " + calc.soma(5, 2));
		
		
	}

}
