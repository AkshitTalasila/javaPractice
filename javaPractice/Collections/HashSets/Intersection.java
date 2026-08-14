package edu.umass;
import java.util.*;

public class Intersection{

	public static void main(String[] args){

		Set<String> setA = new HashSet<>(Arrays.asList("Java", "Python", "SQL", "JavaScript", "C++"));
		Set<String> setB = new HashSet<>(Arrays.asList("Java", "SQL", "HTML", "Python", "C#"));

		System.out.println("Set A");
		setA.forEach(i->System.out.println(i));

		System.out.println();
		System.out.println("Set B");
		setB.forEach(System.out::println);

		System.out.println();
		Set<String> setUnion = new HashSet<>(setA);
		setUnion.retainAll(setB);
		System.out.println("Intersection of SetA and SetB");
		setUnion.forEach(System.out::println);
	}
}
