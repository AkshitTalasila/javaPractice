package edu.umass;
import java.util.*;
import java.util.function.*;

public class Problem7{

	public static void main(String[] args){
	
		Integer[] numbers = new Integer[50];
		for(int i=0;i<numbers.length;i++){
		
			numbers[i] = i+1;
		}
		List<Integer> numByAnd= new ArrayList<>(List.of(numbers));
		List<Integer> numByOr = new ArrayList<>(List.of(numbers));
		List<Integer> numByNeither = new ArrayList<>(List.of(numbers));
		
		Predicate<Integer> divByThree = i-> i%3==0;
		Predicate<Integer> divByFive = i-> i%5==0;
		
		numByAnd.removeIf(divByThree.and(divByFive).negate());
		System.out.println(numByAnd);
		numByOr.removeIf(divByThree.or(divByFive).negate());
		System.out.println(numByOr);
		numByNeither.removeIf(divByThree.or(divByFive));
		System.out.println(numByNeither);
			
	}
}
