package edu.umass;
import java.util.*;

public class Problem5{

	public static void main(String[] args){

		HashSet<String> postA = new HashSet<>(Arrays.asList("java", "coding", "sets", "hashset", "collections", "programming"));
		HashSet<String> postB = new HashSet<>(Arrays.asList("java", "treeset", "sets", "collections", "arrays", "programming"));
		
		System.out.println("Set A " +postA);
		System.out.println("Set B " +postB);
		Set<String> intersection = new HashSet<>(postA);
		intersection.retainAll(postB);
		System.out.println("Intersection"+intersection);
		
		Set<String> aDiffB = new HashSet<>(postA);
		aDiffB.removeAll(postB);
		System.out.println("A diff B"+aDiffB);
	
		Set<String> bDiffA = new HashSet<>(postB);
		bDiffA.removeAll(postA);
		System.out.println("B diff A"+bDiffA);
		
	}
}
