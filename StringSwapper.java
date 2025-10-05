package com.codegnan.stringprogramms;
import java.util.Scanner;
public class StringSwapper {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter First String:");
		String str1=scanner.nextLine();
		System.out.println("Enter Second String:");
		String str2=scanner.nextLine();
  System.out.println("Before swapping : Str1="+str1+"and str2 is" +str2);
  str1=str1+str2;
  str2=str1.substring(0,str1.length()-str2.length());
  
  str1=str1.substring(str2.length());
  System.out.println("After swapping:str1="+str1+"str2"+ str2);
	}

}
