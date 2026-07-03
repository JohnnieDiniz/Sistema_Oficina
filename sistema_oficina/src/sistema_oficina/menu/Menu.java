package sistema_oficina.menu;

import java.util.Scanner;

public class Menu {
	
	public static void exibirMenu() {
		
		System.out.println("*****************************************************");
		System.out.println("                                                     ");
		System.out.println("                  Sistema - Oficina                  ");
		System.out.println("                                                     ");
		System.out.println("*****************************************************");
		System.out.println("                                                     ");
		System.out.println("         1 - Cadastrar Cliente/Veículo.              ");
		System.out.println("         2 - Listar Atendimentos.                    ");
		System.out.println("         3 - Buscar Atendimento por Chassi/Placa.    ");
		System.out.println("         4 - Atualizar Status do Serviço.            ");
		System.out.println("         5 - Remover Atendimento.                    ");
		System.out.println("         0 - Sair                                    ");
		System.out.println("                                                     ");
		System.out.println("*****************************************************");
		System.out.println("Entre com a opção desejada:                          ");
		System.out.println("                                                     ");
		
	}
	
	
	public static void sobre() {
	    System.out.println("\n*********************************************************");
	    System.out.println("Volte Sempre!");
	    System.out.println("Projeto Desenvolvido por:");
	    System.out.println("João Vitor Diniz Alves - joao.vitor.diniz@outlook.com");
	    System.out.println("github.com/JohnnieDiniz");
	    System.out.println("*********************************************************");
	}
	
	
	public static void keyPress(Scanner leia) {
		System.out.println("\n\nPressione Enter para continuar...");
		leia.nextLine();
	}

}
