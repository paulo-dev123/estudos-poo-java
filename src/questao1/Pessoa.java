package questao1;

public class Pessoa {

	private int idade;
	private String nome;
	
	Pessoa(int idade, String nome){
	this.idade = idade;	
	this.nome = nome;
		
		
	}
	
	public int getIdade() {
		return idade;
		
	}
	
	public String getNome() {
		return nome;
		
	}
	
	public void apresentar() {
	System.out.println("Meu nome é " + nome + " e tenho " + idade + " anos.");	
		
	
	}
	
	
}
