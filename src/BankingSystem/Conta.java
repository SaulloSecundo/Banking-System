package BankingSystem;

public abstract class Conta {
	
	protected static int num_conta = 100;
	
	private int conta;
	private String cliente;
	private double saldo;
	
	
	
	public Conta(String _cliente, double _saldo) {
		num_conta++;
		conta = num_conta;
		this.cliente = _cliente;
		this.saldo = _saldo;
	}
	
	protected boolean depositar(double valor_deposito) {
		if(valor_deposito > 0) {
			saldo+=valor_deposito;
			return true;
		}else {
			return false;
		}
	}
	
	public abstract boolean sacar(double valor);
	
	public abstract void transferir(double valor, Conta conta_alvo);
	
	public abstract String tipoConta();

	
	public int getConta() {
		return conta;
	}

	public String getCliente() {
		return cliente;
	}

	public double getSaldo() {
		return saldo;
	}
	

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	
}
