package questao2;

public class ContaBancaria {

	private String titular;
	private double saldo;

	ContaBancaria(String titular, int saldo) {
		this.titular = titular;
		this.saldo = saldo;

	}

	public void depositar(double valor) {
		saldo += valor;
		System.out.println("Seu saldo agora é " + saldo);
	}

	public void sacar(double valor) {
		if (valor <= saldo) {
			saldo -= valor;
			System.out.println("Você sacou " + valor + " seu saldo agora é " + saldo);
		} else {
			System.out.println("Saldo insuficiente");
		}
	}

	public void exibirSaldo() {
		System.out.println("[Titular]: " + titular + " | [Saldo]: " + saldo);

	}

}
