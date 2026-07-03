package sistema_oficina.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import sistema_oficina.menu.Menu;

public class Main {

	public static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {

		int opcao;

		while (true) {

			Menu.exibirMenu();
			
			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 5");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println("\nSistema Oficina Mecânica finalizado. Volte sempre!");
				Menu.sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println("Cadastrar Cliente/Veículo\n\n");
				Menu.keyPress(leia);
				break;
			case 2:
				System.out.println("Listar Atendimentos\n\n");
				Menu.keyPress(leia);
				break;
			case 3:
				System.out.println("Buscar Atendimento por Chassi/Placa\n\n");
				Menu.keyPress(leia);
				break;
			case 4:
				System.out.println("Atualizar Status do Serviço\n\n");
				Menu.keyPress(leia);
				break;
			case 5:
				System.out.println("Remover Atendimento \n\n");
				Menu.keyPress(leia);
				break;
			default:
				System.out.println("\nOpção Inválida!\n");
				Menu.keyPress(leia);
				break;
			}
		}
	}

}
