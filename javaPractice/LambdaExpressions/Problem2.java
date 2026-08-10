package edu.umass;
import java.util.*;

public class Problem2{
	
	public static void main(String[] args){

		int[] numbers = new int[10];
		Random rand = new Random();
		for(int i=0;i<numbers.length;i++){
			
			numbers[i] = rand.nextInt(100);
		}

		System.out.println(Arrays.toString(numbers));
		Arrays.setAll(numbers,i->{

			return numbers[i]*numbers[i];
		});

		System.out.println(Arrays.toString(numbers));
	}	
}
