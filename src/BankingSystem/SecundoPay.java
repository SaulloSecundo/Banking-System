package BankingSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class SecundoPay {

	public static void main(String[] args) {
		
		Scanner leitor = new Scanner(System.in);
		
		ArrayList<Conta> contas = new ArrayList<Conta>();
		boolean menu = true;
		
		System.out.println("\n<<<<<<<<<<<<<<<<<<<  BEM VINDO AO BANCO SECUNDOPAY  >>>>>>>>>>>>>>>>>>>");
		System.out.println("_______________________________________________________________________\n");
		System.out.println("Para iniciarmos o atendimento, selecione uma das opções abaixo:");
		
		while(menu) {
			
			System.out.println("\n1. CRIAR CONTA\n"
					 + "2. REALIZAR DEPÓSITO\n"
					 + "3. REALIZAR SAQUE\n"
					 + "4. REALIZAR TRANSFERÊNCIA\n"
					 + "5. LISTAR CONTAS\n"
					 + "6. CALCULAR TOTAL DE TRIBUTOS\n"
					 + "7. SAIR\n");
			
			System.out.println("Qual operação deseja realizar nesse momento (1,2,3,4,5,6 ou 7)?");
			int opcao = leitor.nextInt();
			
			leitor.nextLine();
			
			switch(opcao) {
				
				case 1:
					System.out.println("Informe o nome do cliente: ");
					String nome_cliente = leitor.nextLine();
					
					System.out.println("Opções de contas:\n"
							+ "\n       1. CONTA CORRENTE\n"
							+ "       2. CONTA POUPANÇA\n");
					
					int tipo_conta;
					
					do {
					
						System.out.println("Escolha um tipo de conta dentre as opções fornecidas. (1 ou 2)?");
						tipo_conta = leitor.nextInt();
						leitor.nextLine();
					
					}while(tipo_conta != 1 && tipo_conta != 2);
					
					if(tipo_conta == 1) {
						contas.add(new ContaCorrente(nome_cliente, 0.0));
						System.out.println("Conta corrente criada com sucesso!\n");
						
					}else{
						contas.add(new ContaPoupanca(nome_cliente, 0.0));
						System.out.println("Conta poupança criada com sucesso!\n");
					}
					
					break;
				
				case 2:
					System.out.println("Informe o número da conta: ");
					int num_conta_deposito = leitor.nextInt();
					
					boolean conta_deposito_existe = false;
					
					for(Conta conta : contas) {
						if(conta.getConta() == num_conta_deposito) {
							System.out.println("Informe o valor que deseja depositar: ");
							double valor = leitor.nextDouble();
							
							if(conta.depositar(valor)) {
								System.out.println("Depósito realizado com sucesso!\n");
							}else {
								System.out.println("Falha na operação. Verifique a validade do valor fornecido.\n");
							}
							conta_deposito_existe = true;
						}
					}
					
					if(!conta_deposito_existe) {
						System.out.println("Falha na operação. A conta informada não existe.\n");
					}
					
					break;
					
				case 3:
					
					System.out.println("Informe o número da conta: ");
					int num_conta_saque = leitor.nextInt();
					
					boolean conta_saque_existe = false;
					
					for(Conta conta : contas) {
						if(conta.getConta() == num_conta_saque) {
							System.out.println("Informe o valor que deseja sacar: ");
							double valor = leitor.nextDouble();
							
							if(conta.sacar(valor)) {
								System.out.println("Saque realizado com sucesso!\n");
							}else {
								System.out.println("Saldo insuficiente!.\n");
								System.out.println("Em caso de conta corrente, a taxa aplicada no valor do saque pode tornar o total a ser sacado maior que o saldo atual disponível. \n");
							}
							conta_saque_existe = true;
						}
					}
					
					if(!conta_saque_existe) {
						System.out.println("Falha na operação. A conta informada não existe.\n");
					}
					
					break;
					
				case 4:
					System.out.println("Informe o número da conta de origem: ");
					int num_conta_origem = leitor.nextInt();
					
					System.out.println("Informe o número da conta de destino: ");
					int num_conta_destino = leitor.nextInt();
					
					Conta contaOrigem = null;
					
					for (Conta c : contas) {
					    if (c.getConta() == num_conta_origem) {
					    	contaOrigem = c;
					        break;
					    }
					}
					
					Conta contaDestino = null;
					
					for (Conta c : contas) {
					    if (c.getConta() == num_conta_destino) {
					    	contaDestino = c;
					        break;
					    }
					}
					
					if(contaOrigem == null || contaDestino == null) {
						System.out.println("Falha na operação. Verifique a existência das contas informadas.\n");
					}else {
						System.out.println("Informe o valor que deseja transferir: ");
						double valor = leitor.nextDouble();
						
						contaOrigem.transferir(valor, contaDestino);
					}
					
					break;
					
				case 5:
					System.out.println("______________________________ CONTAS CADASTRADAS _____________________________\n");
					System.out.println(" ");
					
					for(Conta conta : contas) {
						System.out.println("Número da conta: " + conta.getConta());
						System.out.println("Cliente: " + conta.getCliente());
						System.out.println("Saldo atual: R$" + conta.getSaldo());
						System.out.println("Tipo da conta: " + conta.tipoConta());
						System.out.println("\n_________________________________________________________________________________\n");
					}
					
					break;
					
				case 6:
					
					double totalTributos = 0.0; 
					
					for (Conta conta : contas) { 
						// Verifica se a conta da iteração atual implementa a interface ITributavel 
						if (conta instanceof ITributavel) { 
						// Se sim, fazemos um "cast" para poder chamar o método da interface 
							ITributavel contaTributavel = (ITributavel) conta; 
							totalTributos += contaTributavel.calculaTributos(); 
						}
					} 
					
					System.out.println("\n================================================================================="); 
					System.out.println("\nTotal de tributos a recolher: R$ " + totalTributos); 
					System.out.println("\n================================================================================="); 
					
					break;
					
				case 7:
					System.out.println("\n====================================================================================");
					System.out.println("                              OBRIGADO PELA PREFERÊNCIA                             ");
					System.out.println("====================================================================================\n");
				
					menu = false;
		            break;
		            
				default:
					System.out.println("Opção inválida! Escolha uma das opções disponíveis: ");
			}
			
		}
		
	}

}
