package com.termo;

import java.util.Scanner;

public class ConsoleMenu {
	Scanner scanner = new Scanner(System.in);
	public void menu() {
		int option = 0;
		
				
				while(option != 3) {
					
					ConsoleUI.printHeader();
					ConsoleUI.printMenu();
					
					option = scanner.nextInt();
					
					switch(option) {
					case 1:
						Playing playing = new Playing();
						playing.playerIsPlaying();
						break;
					case 2:
						PlayingDueto playing2 = new PlayingDueto();
						playing2.playerIsPlaying();
						break;
					case 3:
						System.out.print("ADEUS");
						break;
						default:
							System.out.print("OPCAO INVALIDA");
					}
				}
	}
}
