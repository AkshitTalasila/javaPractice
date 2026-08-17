package edu.umass;
import java.util.*;

public class Problem6{


	public static void main(String[] args){

		String paragraph = "Java is a powerful language and Java is used for programming. Programming with Java can be fun and learning Java is rewarding.";

		paragraph = paragraph.toLowerCase();
		
		String[] words = paragraph.split("\\s");

		Set<String> wordSet = new HashSet<>();
	
		System.out.println("Words that only appear once");	
		for(String s:words){


			if(wordSet.add(s)){
			
				System.out.println(s);
			}
		}
	}
}
