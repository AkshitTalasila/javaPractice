package edu.umass;
import java.util.*;

public class Problem1{

	public static void main(String[] args){

		List<String> fruits = new ArrayList<>(List.of("apple", "banana", "orange", "apple", "grape", "banana", "kiwi", "orange", "apple", "mango", "grape"));
		
		Set<String> fruitsOriginal = new HashSet<>(fruits);
		System.out.println(fruits);
		System.out.println("Length of arraylist" +fruits.size());
		System.out.println();
		System.out.println(fruitsOriginal);
		System.out.println("Length of set"+fruitsOriginal.size());
	}
}
