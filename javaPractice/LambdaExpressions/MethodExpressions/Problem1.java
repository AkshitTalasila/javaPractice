package edu.umass;
import java.util.*;
import java.util.function.*;

public class Problem1{

	public static int square(int n){

		return n*n;
	}


	public static List<Integer> helper(List<Integer> nums,Function<Integer,Integer> ops){
		
		for(int i=0;i<nums.size();i++){
			
			nums.set(i,ops.apply(nums.get(i)));
		}

		return nums;
	}

	public static void main(String[] args){

		List<Integer> nums = new ArrayList<>();
		Random rand = new Random();

		for(int i=0;i<10;i++){

			nums.add(rand.nextInt(10));
		}
	
		System.out.println(nums);
		List<Integer> num = helper(nums,Problem1::square);
		System.out.println(num);
	}
}
