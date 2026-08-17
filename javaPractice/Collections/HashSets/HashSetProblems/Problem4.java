package edu.umass;
import java.util.*;

public class Problem4{

	public static void main(String[] args){

		NavigableSet<Integer> thresholds = new TreeSet<>(Arrays.asList(10, 20, 30, 40, 50, 60, 70));
		Random random = new Random();


		int temp = random.nextInt(100);	
		System.out.println("This is the live temp "+temp);
		System.out.println("Closest higher temp in threshold = " +thresholds.higher(temp));
		System.out.println("Closest lower temp in threshold = " +thresholds.lower(temp));
		
	}
}
