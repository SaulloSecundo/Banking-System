package BankingSystem;

public class ContaCorrente extends Conta implements ITributavel{
		
	public ContaCorrente(String _cliente, double _saldo) {
		super(_cliente, _saldo);
	}
	

	@Override
	public boolean sacar(double valor) {
		
		if(valor < 0 || valor > getSaldo()) {
			return false;
		}else if((valor*0.05 + valor) > getSaldo()) {
			return false;
		}else {
			setSaldo(getSaldo() - (valor*0.05 + valor));
			return true;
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
	public double calculaTributos() {
		
		double tributo = getSaldo()*0.01;
		
		return tributo;
	}

	@Override
	public String tipoConta() {
		return "CONTA CORRENTE";
	}

}
