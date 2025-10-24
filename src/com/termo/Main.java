package com.termo;

public class Main {

	public static void main(String[] args) {
		
	    System.out.print("\033[H\033[2J");
	    System.out.flush();
		
		Termo termo1 = new Termo();
		

        System.out.println(Colors.ConsoleColors.GREEN +
                "                                                                         ████████╗███████╗██████╗ ███╗   ███╗ ██████╗ \n" +
                "                                                                         ╚══██╔══╝██╔════╝██╔══██╗████╗ ████║██╔═══██╗\n" +
                "                                                                            ██║   █████╗  ██████╔╝██╔████╔██║██║   ██║\n" +
                "                                                                            ██║   ██╔══╝  ██╔══██╗██║╚██╔╝██║██║   ██║\n" +
                "                                                                            ██║   ███████╗██║  ██║██║ ╚═╝ ██║╚██████╔╝\n" +
                "                                                                            ╚═╝   ╚══════╝╚═╝  ╚═╝╚═╝     ╚═╝ ╚═════╝ " +
                Colors.ConsoleColors.RESET);

        
        
		termo1.playingGame();

		
	}

}
