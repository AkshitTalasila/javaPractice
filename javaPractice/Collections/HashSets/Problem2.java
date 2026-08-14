package edu.umass;
import java.util.*;

public class Problem2{

	public static void main(String[] args){

		List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 2, 5, 10, 3, 8, 1, 5, 7, 10, 4, 3, 9));
		Set<Integer> removeDupes = new HashSet<>(numbers);
		System.out.println("OriginalList "+ numbers);
		numbers = new ArrayList<>(removeDupes);
		Collections.sort(numbers,(i,z)->i.compareTo(z));
		System.out.println("Sorted and dupes removed :- " +numbers);
	}
}
