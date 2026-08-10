package edu.umass;
import java.util.*;
import java.util.function.*;

public class Problem6{

	public static List<Integer> helper(List<String> name, Function<String,Integer> ops){

		List<Integer> nums = new ArrayList<>(name.size());
		for(int i=0;i<name.size();i++){
			
			nums.add(ops.apply(name.get(i)));	
		}	
		
		return nums;
	}

	public static void main(String[] args){

		List<String> name = new ArrayList<>(List.of("Cat", "Java", "Computer", "Lambda", "Programming", "Code", "Function", "Hello", "World", "Developer"));

		System.out.println(name);

		System.out.println(helper(name,i->i.length()));
	}
}
