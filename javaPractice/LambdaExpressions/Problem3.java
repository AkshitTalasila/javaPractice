package edu.umass;
import java.util.*;

public class Problem3{

	public static void main(String[] args){
		
		List<String> sentences = new ArrayList<>();
		sentences.add("  the quick brown fox");
		sentences.add("hello there friend  ");
		sentences.add("   java is fun");
		sentences.add("good morning ");
		sentences.add("  lambda expressions rock");
		
		sentences.replaceAll(i->{
		
			i = i.trim();
			i = Character.toUpperCase(i.charAt(0))+(i.substring(1));
			return i;	
		});

		System.out.println(sentences);
	}
}
