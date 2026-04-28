package questao2;

public class Main {

	public static void main(String[] args) {
	ContaBancaria cb = new ContaBancaria("Paulo Victor Ribeiro Gomes", 500 );
	
	cb.depositar(3000);
	cb.sacar(500);
	cb.sacar(5000);
	
	cb.exibirSaldo();
	
	
	
	}
}
