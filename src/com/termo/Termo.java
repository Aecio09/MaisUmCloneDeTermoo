package com.termo;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Termo {
	private String selectedWord;
	private ArrayList<String> words;
	private String playerInput;
	private int    triesToGuess;
	private Scanner input;
	
	public String getSelectedWord() { 
		return selectedWord;
		}
	public void setSelectedWord(String selectedWord) {
		this.selectedWord = selectedWord; 
		}
	public ArrayList<String> getWords() {
		return words; 
		}
	public String getPlayerInput() {
		return playerInput; 
		}
	public int getTriesToGuess() { 
		return triesToGuess; 
		}
	public Scanner getInput() { 
		return input; 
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
	public void setWords(ArrayList<String> words) {
		this.words = words; 
		}
	
	public void wordToGuess() {
		this.words = new ArrayList<>();
		this.words.add("carta");
		this.words.add("nuvem");
		this.words.add("gatos");
		this.words.add("cabra");
		this.words.add("verde");
		this.words.add("praia");
		this.words.add("pedra");
		this.words.add("agora");
		this.words.add("mundo");
		this.words.add("poder");
		this.words.add("amigo");
		this.words.add("tempo");
		this.words.add("valor");
		this.words.add("viver");
		this.words.add("livro");
		this.words.add("pista");
		this.words.add("massa");
		this.words.add("dessa");
		this.words.add("certo");
		this.words.add("outro");
		this.words.add("neste");
		this.words.add("falar");
		this.words.add("comer");
		this.words.add("motor");
		this.words.add("prazo");
		this.words.add("culpa");
		this.words.add("dados");
		this.words.add("aonde");
		this.words.add("faria");
		this.words.add("beber");
		this.words.add("andar");
		this.words.add("casas");
		this.words.add("horas");
		this.words.add("coroa");
		this.words.add("fator");
		this.words.add("filme");
		this.words.add("porta");
		this.words.add("grade");
		this.words.add("chama");
		this.words.add("pedir");
		this.words.add("fugir");
		this.words.add("vozes");
		this.words.add("bicho");
		this.words.add("bambu");
		this.words.add("cajus");
		this.words.add("dunas");
		this.words.add("furos");
		this.words.add("gelos");
		this.words.add("juros");
		this.words.add("lados");
		this.words.add("matos");
		this.words.add("obras");
		this.words.add("pulos");
		this.words.add("risos");
		this.words.add("ratos");
		this.words.add("solto");
		randomizeWord();
	}
	
	public void randomizeWord() {
		Random random = new Random();
		int wordIndex = random.nextInt(this.words.size());
		this.selectedWord = this.words.get(wordIndex);
	}
	
	public boolean playingGame() {
		this.triesToGuess = 0;
		this.input = new Scanner(System.in);
		boolean firstTry = true;
		
		wordToGuess();
		
		while(this.triesToGuess < 5) {
			if(firstTry) {
				System.out.print(Colors.ConsoleColors.GREEN +
					"                                                                               ┌───────────────────────────────┐\n" +
					"                                                                               │  QUAL PALAVRA VOCÊ ESCOLHE?   │\n" +
					"                                                                               └───────────────────────────────┘\n"
					+ Colors.ConsoleColors.RESET);
				
				
				firstTry = false;
			}
			
			String inputWord = input.nextLine();
			
			System.out.print("\u001B[1A");
			System.out.print("\u001B[2K");
			
			if(inputWord.length() != 5) {
				System.out.println("TEM QUE SER DE CINCO LETRAS");
				break;
			}
			
			StringBuilder line = new StringBuilder();
			for(int i = 0; i < this.selectedWord.length(); i++) {
				char typedWord = inputWord.charAt(i);
				char correctWord = this.selectedWord.charAt(i);
				
				if(typedWord == correctWord) {
					line.append(Colors.ConsoleColors.GREEN + "[" + typedWord + "]" + Colors.ConsoleColors.RESET);
				} else if (this.selectedWord.contains(String.valueOf(typedWord))) {
					line.append(Colors.ConsoleColors.YELLOW + "[" + typedWord + "]" + Colors.ConsoleColors.RESET);
				} else {
					line.append("[" + typedWord + "]" + Colors.ConsoleColors.RESET);
				}
			}
			

			System.out.println("                                                                                        " + line);
			
			if(this.selectedWord.equalsIgnoreCase(inputWord)) {
				System.out.println(Colors.ConsoleColors.GREEN +
						"                                                                               ┌───────────────────────────────┐\n" +
						"                                                                               │VOCE GANHOU A PALAVRA ERA " + Colors.ConsoleColors.CYAN + this.selectedWord.toUpperCase() + Colors.ConsoleColors.GREEN + "│\n" +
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
				"                                                                               │VOCE PERDEU A PALAVRA ERA " + Colors.ConsoleColors.CYAN + this.selectedWord.toUpperCase() + Colors.ConsoleColors.GREEN + "│\n" +
				"                                                                               └───────────────────────────────┘\n"
				+ Colors.ConsoleColors.RESET);
		return false;
	}
}
