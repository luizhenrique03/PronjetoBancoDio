package projetoBanco;	

public class aplicacao {
	
	public static void main(String[] args) {
		Cliente	luiz = new Cliente();
		luiz.setnome("luiz");
		
		
	Conta cc = new ContaCorrente(luiz);
	cc.depositar(100);
	Conta poupanca= new ContaPoupanca(luiz);
 cc.transferir(40, poupanca);
	cc.imprimirExtrato();
	poupanca.imprimirExtrato();
}
}