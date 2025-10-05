package com.codegnan.stringprogramms;

public class PalindromeCheck {
    public static boolean isPalindrome(String str) {
	int left=0;
	int right=str.length()-1;
	while(left<right) {
		if(str.charAt(left)!=str.charAt(right)) {
			
				return false;
			}
			left++;
			right--;
		}
		return true;
	}

	public static void main(String[] args) {
		 String input1="racecar";
		 String input2="heello";
		 System.out.println(input1+"is Palindrome"+isPalindrome(input1));
		 System.out.println(input2+"is Palindrome"+isPalindrome(input2));
		 

	}

}
