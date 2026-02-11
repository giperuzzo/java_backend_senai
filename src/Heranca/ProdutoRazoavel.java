package Heranca;

public class ProdutoRazoavel extends Produto{
	
	@Override
	public void desconto() {
		System.out.println(this.preco=this.preco*0.85);
	}

}
