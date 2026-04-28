package questao4;

public class Produto {

	private String nome;
	private double preço;
	private int quantidade;
	
	Produto(String nome, double preço, int quantidade){
		this.nome = nome;
		this.preço = preço;
		this.quantidade = quantidade;
		
	}
	
	public void vender(int qtd){
		if(qtd <= quantidade) {
		quantidade -= qtd;	
		}else {
			System.out.println("Estoque insuficiente");
			
		}
	}
	
	public void reporEstoque(int qtd) {
		quantidade += qtd;
		
	}
	
	public void exibirInfo() {
		System.out.println("[Produto]:" + nome + " |[Preço]: "+ preço + " |[Estoque]:" + quantidade);
	}
	
}
