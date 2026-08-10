package edu.umass;
import java.util.*;

public class Problem4{

	public static boolean isPrime(int num){
		if(num<2){
		
			return false;
		}else if(num ==2){
			
			return true;
		}else{

			for(int i =2;i<num;i++){
				
				if(num%i==0){
					
					return false;
				}
			}
		}

		return true;
	}


	public static void main(String[] args){
	
		ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(
		    2, 3, 4, 5, 7, 8, 10, 11, 13, 15,
		    0, -2, -3, -5, -7, -11, 17, 20
		));

		System.out.println(numbers);

		numbers.removeIf(i->isPrime(i));
		
		System.out.println(numbers);
	}
}
