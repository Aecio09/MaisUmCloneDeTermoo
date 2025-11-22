package com.termo;

import java.util.Scanner;

import com.termo.Termo.status;


public class PlayingDueto extends Playing {
	
	Termo termo2 = new Termo();
	
	public boolean playerIsPlaying() {
		this.input = new Scanner(System.in);
		boolean firstTry = true;
		ConsoleUI.printHeader();
		termo.wordToGuess();
		termo2.wordToGuess();
		int win = 0;
		
		String[] wrongLine1 = {"[Q]","[W]", "[E]", "[R]", "[T]", "[Y]", "[U]", "[I]", "[O]", "[P]"};
		String[] wrongLine2 = {"[A]","[S]", "[D]", "[F]", "[G]", "[H]", "[J]", "[K]", "[L]"};
		String[] wrongLine3 = {"[Z]","[X]", "[C]", "[V]", "[B]", "[N]", "[M]"};
		
		while(this.triesToGuess < 6) {
			
			if(firstTry) {
				ConsoleUI.printFirstTry();
				
				firstTry = false;
			}
			System.out.printf("\u001B[%d;90H", 10 + triesToGuess);

			String wordInput = input.nextLine();
			
			System.out.print("\u001B[1A");
			System.out.print("\u001B[2K");
			
			while(wordInput.length() != 5) {
				System.out.printf("\u001B[%d;90H", 10 + triesToGuess);
				wordInput = input.nextLine();
				System.out.print("\u001B[1A");
				System.out.print("\u001B[2K");
			}
			
			StringBuilder line = new StringBuilder();
			StringBuilder line2 = new StringBuilder();
			
			Termo.status[] letterstatus = termo.checkWord(wordInput);
			Termo.status[] letterstatus2 = termo2.checkWord(wordInput);
			
			
			for(int i = 0; i < wordInput.length(); i++) {
				char typedLetter = wordInput.charAt(i);
				status a = letterstatus[i];
				status b = letterstatus2[i];
				
				if(a == Termo.status.isCORRECT) {
					line.append(Colors.ConsoleColors.GREEN + "[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
					for(int  j = 0; j < wrongLine1.length; j++) {
						if(wrongLine1[j].equalsIgnoreCase("[" + typedLetter + "]")) {
							wrongLine1[j] = Colors.ConsoleColors.GREEN + wrongLine1[j] + Colors.ConsoleColors.RESET;
						}
					}
					for(int  j = 0; j < wrongLine2.length; j++) {
						if(wrongLine2[j].equalsIgnoreCase("[" + typedLetter + "]")) {
							wrongLine2[j] = Colors.ConsoleColors.GREEN + wrongLine2[j] + Colors.ConsoleColors.RESET;
						}
					}
					for(int  j = 0; j < wrongLine3.length; j++) {
						if(wrongLine3[j].equalsIgnoreCase("[" + typedLetter + "]")) {
							wrongLine3[j] = Colors.ConsoleColors.GREEN + wrongLine3[j] + Colors.ConsoleColors.RESET;
						}
					}
				}
			 else if (a == Termo.status.isPRESENT) {
				line.append(Colors.ConsoleColors.YELLOW + "[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
				for(int  j = 0; j < wrongLine1.length; j++) {
					if(wrongLine1[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine1[j] = Colors.ConsoleColors.YELLOW + wrongLine1[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine2.length; j++) {
					if(wrongLine2[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine2[j] = Colors.ConsoleColors.YELLOW + wrongLine2[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine3.length; j++) {
					if(wrongLine3[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine3[j] = Colors.ConsoleColors.YELLOW + wrongLine3[j] + Colors.ConsoleColors.RESET;
					}
				}
			} else if (a == Termo.status.isWRONG) {
				line.append("[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
				for(int  j = 0; j < wrongLine1.length; j++) {
					if(wrongLine1[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine1[j] = Colors.ConsoleColors.RED + wrongLine1[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine2.length; j++) {
					if(wrongLine2[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine2[j] = Colors.ConsoleColors.RED + wrongLine2[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine3.length; j++) {
					if(wrongLine3[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine3[j] = Colors.ConsoleColors.RED + wrongLine3[j] + Colors.ConsoleColors.RESET;
					}
					// essa area é do letterstatus2
				}
				
			}
				if(b == Termo.status.isCORRECT) {
					line2.append(Colors.ConsoleColors.GREEN + "[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
					for(int  j = 0; j < wrongLine1.length; j++) {
						if(wrongLine1[j].equalsIgnoreCase("[" + typedLetter + "]")) {
							wrongLine1[j] = Colors.ConsoleColors.GREEN + wrongLine1[j] + Colors.ConsoleColors.RESET;
						}
					}
					for(int  j = 0; j < wrongLine2.length; j++) {
						if(wrongLine2[j].equalsIgnoreCase("[" + typedLetter + "]")) {
							wrongLine2[j] = Colors.ConsoleColors.GREEN + wrongLine2[j] + Colors.ConsoleColors.RESET;
						}
					}
					for(int  j = 0; j < wrongLine3.length; j++) {
						if(wrongLine3[j].equalsIgnoreCase("[" + typedLetter + "]")) {
							wrongLine3[j] = Colors.ConsoleColors.GREEN + wrongLine3[j] + Colors.ConsoleColors.RESET;
						}
					}
				}
			 else if (b == Termo.status.isPRESENT) {
				line2.append(Colors.ConsoleColors.YELLOW + "[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
				for(int  j = 0; j < wrongLine1.length; j++) {
					if(wrongLine1[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine1[j] = Colors.ConsoleColors.YELLOW + wrongLine1[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine2.length; j++) {
					if(wrongLine2[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine2[j] = Colors.ConsoleColors.YELLOW + wrongLine2[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine3.length; j++) {
					if(wrongLine3[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine3[j] = Colors.ConsoleColors.YELLOW + wrongLine3[j] + Colors.ConsoleColors.RESET;
					}
				}
			} else if (b == Termo.status.isWRONG) {
				line2.append("[" + typedLetter + "]" + Colors.ConsoleColors.RESET);
				for(int  j = 0; j < wrongLine1.length; j++) {
					if(wrongLine1[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine1[j] = Colors.ConsoleColors.RED + wrongLine1[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine2.length; j++) {
					if(wrongLine2[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine2[j] = Colors.ConsoleColors.RED + wrongLine2[j] + Colors.ConsoleColors.RESET;
					}
				}
				for(int  j = 0; j < wrongLine3.length; j++) {
					if(wrongLine3[j].equalsIgnoreCase("[" + typedLetter + "]")) {
						wrongLine3[j] = Colors.ConsoleColors.RED + wrongLine3[j] + Colors.ConsoleColors.RESET;
					}
			}
			}
			}
			ConsoleUI.printLineDueto(line, line2);
			ConsoleUI.printKeys(wrongLine1, wrongLine2, wrongLine3);

//			if(termo.getSelectedWord().equalsIgnoreCase(wordInput) && termo2.getSelectedWord().equals(wordInput)) {
//				ConsoleUI.printWin(termo.getSelectedWord());
//				this.input.nextLine();
//					return true;
//			}
			
			if(termo.getSelectedWord().equals(wordInput)) {
				win++;
			}
			if(termo2.getSelectedWord().equals(wordInput)) {
				win++;
			}
			if(win == 2) {
				ConsoleUI.printWin(wordInput);
			}
			
			
			firstTry = false;
			this.triesToGuess++;
		}
		System.out.println();
		ConsoleUI.printLoose(termo.getSelectedWord());
		ConsoleUI.returnMenu();
		this.input.nextLine();
		

		return firstTry;
	}
	
	
	
	
	
	
}
