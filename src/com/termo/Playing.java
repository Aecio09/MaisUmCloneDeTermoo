package com.termo;

import java.util.Scanner;

import com.termo.Termo.status;

public class Playing {
	private Scanner input;
	@SuppressWarnings("unused")
	private String playerInput;
	private int triesToGuess;
	
	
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
			System.out.printf("\u001B[%d;90H", 10 + triesToGuess); //responsavel para fazer o input descer

			String wordInput = input.nextLine();
			
			System.out.print("\u001B[1A");
			System.out.print("\u001B[2K"); //tabem responsavel pelo input
			
			if(wordInput.length() != 5) {
				ConsoleUI.largeWord();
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
				ConsoleUI.printWin(termo.getSelectedWord());
				return true;
			}
			
			firstTry = false;
			this.triesToGuess++;
		}
		System.out.println();
		ConsoleUI.printLoose(termo.getSelectedWord());
		return false;
	}
}














