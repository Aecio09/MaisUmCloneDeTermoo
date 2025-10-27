package com.termo;

import java.util.ArrayList;
import java.util.Random;

public class Termo {
	private String selectedWord;
	private ArrayList<String> words;
	
	public String getSelectedWord() { 
		return selectedWord;
		}
	public void setSelectedWord(String selectedWord) {
		this.selectedWord = selectedWord; 
		}
	public ArrayList<String> getWords() {
		return words; 
		}
	public void setWords(ArrayList<String> words) {
		this.words = words; 
		}
	public enum status {
		isCORRECT,
		isPRESENT,
		isWRONG
	}
	
	public void wordToGuess() {
		this.words = new ArrayList<>();
		String[] wordsArray = {
			    "carta", "nuvem", "gatos", "cabra", "verde", "praia", "pedra", "agora",
			    "mundo", "poder", "amigo", "tempo", "valor", "viver", "livro", "pista",
			    "massa", "dessa", "certo", "outro", "neste", "falar", "comer", "motor",
			    "prazo", "culpa", "dados", "aonde", "faria", "beber", "andar", "casas",
			    "horas", "coroa", "fator", "filme", "porta", "grade", "chama", "pedir",
			    "fugir", "vozes", "bicho", "bambu", "cajus", "dunas", "furos", "gelos",
			    "juros", "lados", "matos", "obras", "pulos", "risos", "ratos", "solto"
			};
		for(String a : wordsArray) {
			this.words.add(a);
		}

		randomizeWord();
	}
	
	public void randomizeWord() {
		Random random = new Random();
		int wordIndex = random.nextInt(this.words.size());
		this.selectedWord = this.words.get(wordIndex);
	}
	
	public status[] checkWord(String word) {
		
		status[] result = new status[word.length()];
		
		for(int i = 0; i < word.length(); i++) {
			char selectedWordletter = selectedWord.toLowerCase().charAt(i);
			char wordLetter = word.toLowerCase().charAt(i);
			
			if(selectedWordletter == wordLetter) {
				result[i] = status.isCORRECT;
			} 
			else if(selectedWord.contains(String.valueOf(wordLetter))) {
				result[i] = status.isPRESENT;
			}
			else {
				result[i] = status.isWRONG;
			}	
		}
		return result;
	}
}









