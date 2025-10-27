package com.termo;

import java.util.Scanner;

import com.termo.Termo.status;

public class Playing {
	private Scanner input;
	private String playerInput;
	private int triesToGuess;
	
	public Scanner getInput() {
		return input;
	}
	public String getPlayerInput() {
		return playerInput;
	}
	public int getTriesToGuess() {
		return triesToGuess;
	}
	public void setInput(Scanner input) {
		this.input = input;
	}
	public void setPlayerInput(String playerInput) {
		this.playerInput = playerInput;
	}
	public void setTriesToGuess(int triesToGuess) {
		this.triesToGuess = triesToGuess;
	}
	
	Termo termo = new Termo();
	
	public boolean playerIsPlaying() {
		this.input = new Scanner(System.in);
		boolean firstTry = true;
		ConsoleUI.printHeader();
		termo.wordToGuess();
		
		while(this.triesToGuess < 6) {
			
			if(firstTry) {
				ConsoleUI.printFirstTry();
				
				firstTry = false;
			}
			System.out.printf("\u001B[%d;90H", 10 + triesToGuess);

			String wordInput = input.nextLine();
			
			System.out.print("\u001B[1A");
			System.out.print("\u001B[2K");
			
			if(wordInput.length() != 5) {
				System.out.print("TEM QUE TER 5 LETRAS");
				break;
			}
			
			StringBuilder line = new StringBuilder();
			
			Termo.status[] letterstatus = termo.checkWord(wordInput);
			
			
			for(int i = 0; i < wordInput.length(); i++) {
				char typedLetter = wordInput.charAt(i);
				status a = letterstatus[i];
				
				if(a == Termo.status.isCORRECT) {
					line.append(Colors.ConsoleColors.GREEN + "[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
				}
			 else if (a == Termo.status.isPRESENT) {
				line.append(Colors.ConsoleColors.YELLOW + "[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
			} else {
				line.append("[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
			}
			}
			System.out.println("                                                                                        " + line);
			
			if(termo.getSelectedWord().equalsIgnoreCase(wordInput)) {
				System.out.println(Colors.ConsoleColors.GREEN +
						"                                                                               ┌───────────────────────────────┐\n" +
						"                                                                               │VOCE GANHOU A PALAVRA ERA " + Colors.ConsoleColors.CYAN + termo.getSelectedWord().toUpperCase() + Colors.ConsoleColors.GREEN + "│\n" +
						"                                                                               └───────────────────────────────┘\n"
						+ Colors.ConsoleColors.RESET);
				return true;
			}
			
			firstTry = false;
			this.triesToGuess++;
		}
		System.out.println();
		System.out.println(Colors.ConsoleColors.GREEN +
				"                                                                               ┌───────────────────────────────┐\n" +
				"                                                                               │VOCE PERDEU A PALAVRA ERA " + Colors.ConsoleColors.CYAN + termo.getSelectedWord().toUpperCase() + Colors.ConsoleColors.GREEN + "│\n" +
				"                                                                               └───────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
		return false;
	}
}














