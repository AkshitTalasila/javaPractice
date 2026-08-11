package edu.umass;
import java.util.*;

public class Problem2{

	public static void main(String[] args){

		String[] words = {"cat", "elephant", "sun", "computer", "hi", "programming","Java", "extraordinary", "book", "a"};
			
		System.out.println(Arrays.toString(words));
		Comparator<String> caseSensitive = String::compareToIgnoreCase;
		Arrays.sort(words,(caseSensitive).thenComparing(String::length));
		System.out.println(Arrays.toString(words));
		
	}
}
