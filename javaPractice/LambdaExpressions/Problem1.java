package edu.umass;
import java.util.*;

public class Problem1{

	public static void main(String[] args){

		Random rand = new Random();
		int[] numbers = new int[6];
		for(int i=0;i<numbers.length;i++){

			numbers[i] = rand.nextInt(100);
		}

		System.out.println(Arrays.toString(numbers));
		
		List<Integer> numberList = new ArrayList<>();
		for(int i : numbers){

			numberList.add(i);
		}

		numberList.forEach(i->{

			if(i%2 ==0){

				System.out.println(i+" is Even");
			}else{

				System.out.println(i+" is Odd");
			}
		});
	}
}
