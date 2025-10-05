package com.codegnan.stringprogramms;
public class DuplicateCharacterCount {
	public static String removeDuplicates(String str) {
		String result = "";
		
		for (int i = 0; i < str.length(); i++) {
		
			if (!result.contains(String.valueOf(str.charAt(i)))) {
		
				result += str.charAt(i);
			}
		}
		return result;
	}
	public static void main(String[] args) {
		String input = "hello";
		System.out.println("String after removing duplicates: " + removeDuplicates(input));
	}
}


	 
	 
	 
	