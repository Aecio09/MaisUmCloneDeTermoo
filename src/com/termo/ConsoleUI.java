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
}
