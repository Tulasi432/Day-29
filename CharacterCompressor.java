package com.codegnan.stringprogramms;

import java.util.Scanner;

public class CharacterCompressor {
public static String compressRepeatedCharacters(String str) {
	StringBuilder result= new StringBuilder();
	int count=1;
	for(int i=0; i<str.length();i++) {
		if(i+1<str.length()&&str.charAt(i)==str.charAt(i+1)) {
			count++;
		}else {
			result.append(str.charAt(i)).append(count);
			count=1;
		}
	}
	return result.toString();
}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String input = scanner.nextLine();
		String output=compressRepeatedCharacters(input);
		System.out.println("");

	}

}
