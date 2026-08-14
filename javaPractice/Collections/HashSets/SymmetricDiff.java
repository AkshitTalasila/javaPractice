package edu.umass;
import java.util.*;

public class SymmetricDiff{

	public static void main(String[] args){

		Set<String> setA = new HashSet<>(Arrays.asList("Java", "Python", "SQL", "JavaScript", "C++"));
		Set<String> setB = new HashSet<>(Arrays.asList("Java", "SQL", "HTML", "Python", "C#"));

		System.out.println("Set A");
		setA.forEach(i->System.out.println(i));

		System.out.println();
		System.out.println("Set B");
		setB.forEach(System.out::println);

		System.out.println();
		Set<String> setUnion = new HashSet<>(setB);
		setUnion.addAll(setA);
		Set<String> setIntersection = new HashSet<>(setA);
		setIntersection.retainAll(setB);	
		Set<String> setSymDiff = new HashSet<>(setUnion);
		setSymDiff.removeAll(setIntersection);	
		System.out.println("Symmetric difference of setB from setA");
		setSymDiff.forEach(System.out::println);
	}
}
