package questao4;

public class Main {

	public static void main(String[] args) {
		
	Produto mouse = new Produto ("Razer", 300, 4) ;
	
	mouse.exibirInfo();	
	mouse.vender(2);
	mouse.vender(6);
	mouse.reporEstoque(10);
	mouse.exibirInfo();
	
	
	}

}
