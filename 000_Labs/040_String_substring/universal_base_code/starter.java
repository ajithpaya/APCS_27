/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("EEnter a word.");
	String word = sc.nextLine();
	System.out.println(word);
	System.out.println("Letter by letter:");
	String letter = sc.nextLine();
	for(int i=0; i<word.length(); i++){
		System.out.println(i + (word.substring(i, i+1)));
	}


		
	}
}
