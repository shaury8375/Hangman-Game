import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;

class HangmanGame{
	public static void main(String[] args){
		
		String filePath = "words.txt";
		ArrayList<String> words = new ArrayList<>();
		try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
			String line;
			while((line = reader.readLine()) != null){
				words.add(line.trim());
			}
		}
		catch(FileNotFoundException e){
			System.out.print("File not found.");
		}
		catch(IOException e){
			System.out.print("Something separate went wrong.");
			
		}
		Random random = new Random();
		String word = words.get(random.nextInt(words.size())).toLowerCase();
		Scanner scanner =new Scanner(System.in);
		ArrayList<Character> wordState = new ArrayList<>();
		int wrongGuesses = 0;
		System.out.println("***************************");
		System.out.println("Welcome to Hangman in java.");
		System.out.println("***************************");
		for(int i =0;i<word.length();i++){
			wordState.add('_');
		}
		System.out.print("Word: ");
		while(wrongGuesses!=6){
		for(char c : wordState){
			System.out.print(c+" ");
		}
		System.out.print("\n");
		System.out.print(printHangman(wrongGuesses));
		System.out.print("Guess a letter: ");
		char guess = scanner.next().toLowerCase().charAt(0);
		
		if(word.indexOf(guess)>=0){
			System.out.print("Correct guess.\n");
			for(int i=0;i<word.length();i++){
				if(word.charAt(i)==guess){
					wordState.set(i,guess);
				}
			}
			if(!wordState.contains('_')){
				System.out.print(printHangman(wrongGuesses));
				System.out.print("Yay, You won!!!\n");
				System.out.print("The word was: "+word.toUpperCase());
				break;
			}
		}
		else{
			wrongGuesses++;
			System.out.print("Wrong guess.\n");
		}
		}
		if (wrongGuesses>=6){
			System.out.print(printHangman(wrongGuesses));
			System.out.print("Game Over.\n");
			System.out.print("The word was: "+ word.toUpperCase());
		}
		scanner.close();
		
	}
	static String printHangman(int wrongGuesses){
		return switch(wrongGuesses){
			case 0 ->"""
			
			
			
			""";
			case 1 ->""" 
			
			        o
			
			
			""";
			case 2 ->""" 
			
					 o
					 |
					
				
			""";
			case 3 ->""" 
			
					 o
					/|
				
			""";
			case 4 ->""" 
			
					 o
					/|\\
				   
			""";
			case 5 ->""" 
					 o
					/|\\
					/ 
			""";
			case 6 ->""" 
			
					 o
					/|\\
					/ \\
			""";
			default ->" ";
			
		};
	}
}