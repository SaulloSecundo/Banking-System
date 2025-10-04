package BankingSystem;

public class ContaPoupanca extends Conta{

	
	public ContaPoupanca(String _cliente, double _saldo) {
		super(_cliente, _saldo);
	}


	@Override
	public boolean sacar(double valor) {
		if(valor > 0 && valor <= getSaldo()) {
			setSaldo((getSaldo() - valor));
			return true;
		}else {
			return false;
		}
		
	}

	@Override
	public void transferir(double valor, Conta conta_alvo) {
		
		if(sacar(valor) && conta_alvo.depositar(valor)) {			
			System.out.println("Transferência realizada com sucesso!");
		}else {
			System.out.println("Falha na transferência.");
		}
		
	}

	@Override
	public String tipoConta() {
		return "CONTA POUPANÇA";
	}

	
}
