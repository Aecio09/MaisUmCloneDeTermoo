package com.termo;

public class ConsoleUI {
	public static void printHeader() {
	    System.out.print("\033[H\033[2J");
	    System.out.flush();
	    
        System.out.println(Colors.ConsoleColors.GREEN +
                "                                                                         ████████╗███████╗██████╗ ███╗   ███╗ ██████╗ \n" +
                "                                                                         ╚══██╔══╝██╔════╝██╔══██╗████╗ ████║██╔═══██╗\n" +
                "                                                                            ██║   █████╗  ██████╔╝██╔████╔██║██║   ██║\n" +
                "                                                                            ██║   ██╔══╝  ██╔══██╗██║╚██╔╝██║██║   ██║\n" +
                "                                                                            ██║   ███████╗██║  ██║██║ ╚═╝ ██║╚██████╔╝\n" +
                "                                                                            ╚═╝   ╚══════╝╚═╝  ╚═╝╚═╝     ╚═╝ ╚═════╝ " +
                Colors.ConsoleColors.RESET);

	}
	public static void printFirstTry() {
		System.out.print(Colors.ConsoleColors.GREEN +
				"                                                                               ┌───────────────────────────────┐\n" +
				"                                                                               │  QUAL PALAVRA VOCÊ ESCOLHE?   │\n" +
				"                                                                               └───────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
			
	}
	public static void printWin(String word) {
		System.out.println(Colors.ConsoleColors.GREEN +
				"                                                                               ┌───────────────────────────────┐\n" +
				"                                                                               │VOCE GANHOU A PALAVRA ERA " + Colors.ConsoleColors.CYAN + word.toUpperCase() + Colors.ConsoleColors.GREEN + "│\n" +
				"                                                                               └───────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
	}
	public static void printLoose(String word) {
		System.out.println(Colors.ConsoleColors.GREEN +
				"                                                                               ┌───────────────────────────────┐\n" +
				"                                                                               │VOCE PERDEU A PALAVRA ERA " + Colors.ConsoleColors.CYAN + word.toUpperCase() + Colors.ConsoleColors.GREEN + "│\n" +
				"                                                                               └───────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
	}
	public static void largeWord() {
		System.out.println(Colors.ConsoleColors.GREEN +
				"                                                                              ┌─────────────────────────────────┐\n" +
				"                                                                              │ A PALAVRA TEM MAIS QUE 5 LETRAS " + "│\n" +
				"                                                                              └─────────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
	}
	public static void printLine(StringBuilder word) {
		System.out.println("                                                                                        " + word);
	}
	public static void printLineDueto(StringBuilder word, StringBuilder word2) {
		System.out.println("                                                                           " + word + "            " + word2 );
	}
	public static void printKeys(String[] line1, String[] line2, String[] line3) {
		   int centerColumn = 78;

		    System.out.printf("\u001B[%d;%dH", 18, centerColumn);
		    for (String a : line1) System.out.print(a + " ");

		    System.out.printf("\u001B[%d;%dH", 19, centerColumn + 2);
		    for (String a : line2) System.out.print(a + " ");

		    System.out.printf("\u001B[%d;%dH", 20, centerColumn + 4);
		    for (String a : line3) System.out.print(a + " ");
		    System.out.println(); 
	}
	public static void printMenu() {
		   int centerColumn = 88;
		   
		System.out.printf(Colors.ConsoleColors.GREEN + "\u001B[%d;%dH", 9, centerColumn);
		System.out.println("┌────────────────┐");
	    System.out.printf("\u001B[%d;%dH", 10, centerColumn);
		System.out.println("| 1 - JOGAR      |");
	    System.out.printf("\u001B[%d;%dH", 11, centerColumn);
		System.out.println("| 2 - VER RANK   |");
	    System.out.printf("\u001B[%d;%dH", 12, centerColumn);
		System.out.println("| 3 - SAIR       |");
	    System.out.printf("\u001B[%d;%dH", 13, centerColumn);
		System.out.println("└────────────────┘");
	}
	public static void returnMenu() {
		System.out.println(Colors.ConsoleColors.GREEN +
				"                                                                               ┌───────────────────────────────┐\n" +
				"                                                                               │ VOCE QUER VOLTAR PARA O MENU? " + "│\n" +
				"                                                                               └───────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
	}
}
	
	
	
	
	
	