package projetoBanco;

public class Conta {
	
	protected static  int AgenciaPadrao = 001;
	private static int sequencial = 1;
	
	protected int agencia;
	protected int numero;
	protected double saldo;
	private Cliente cliente;
	
	
	public Conta(Cliente cliente){
		this.agencia=AgenciaPadrao;
		this.numero= sequencial++;
		this.cliente=cliente;
	}
		
	public int getAgencia() {
		return agencia;
		}
	public int getNumero() {
		return numero;
		}
	public double getSaldo() {
		return saldo;
		}
	public void sacar(double valor) {
			saldo -= valor;
		}
	public void depositar(double valor ) {
			saldo+=valor; 
		}
	public void transferir(double valor, Conta contaDestino) {
		this.sacar(valor);
		contaDestino.depositar(valor);
		}
	protected void imprimirInfoComuns() {
		System.out.println(String.format("Titular: %s",this.cliente.getNome()));
		System.out.println(String.format("Agencia: %d",this.agencia));
		System.out.println(String.format("Número: %d",this.numero));
		System.out.println(String.format("Saldo: %2f",this.saldo));
	}

	public void imprimirExtrato() {
		// TODO Auto-generated method stub
		
	}
	    
	}
