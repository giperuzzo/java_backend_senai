package Heranca;

public class ProdutoBomEstado extends Produto {
	
	@Override
	public void desconto() {
		System.out.println(this.preco=this.preco*0.9);
	}

}
