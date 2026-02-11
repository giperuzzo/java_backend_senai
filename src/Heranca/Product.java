package Heranca;

public class Product {

	public static void main(String[] args) {
		ProdutoNovo n = new ProdutoNovo();
		ProdutoExcelente e = new ProdutoExcelente();
		ProdutoBomEstado b = new ProdutoBomEstado();
		ProdutoRazoavel r = new ProdutoRazoavel();
		
		
		
		n.setNome("Calça");
		n.setDescricao("Novo");
		n.setPreco(50);
		
		
		r.setNome("Vestido");
		r.setDescricao("Razoavel");
		r.setPreco(140);

		
		e.setNome("Camisa");
		e.setDescricao("Excelente");
		e.setPreco(55);
		
		System.out.println("Nome Produto");
		System.out.println("Produto" + n.getNome());
		System.out.println("Estado: " +n.getDescricao());
		System.out.println("Preço " +n.getPreco());
		n.desconto();
		
		System.out.println("Nome Produto");
		System.out.println("Produto" + r.getNome());
		System.out.println("Estado: " +r.getDescricao());
		System.out.println("Preço: "+r.getPreco());
		System.out.println("Valor com desconto: ");
		r.desconto();
		
		System.out.println("Nome Produto");
		System.out.println("Produto" + e.getNome());
		System.out.println("Estado: " +e.getDescricao());
		System.out.println("Preço: "+e.getPreco());
		System.out.println("Valor com desconto: ");
		e.desconto();
		
	}

}
