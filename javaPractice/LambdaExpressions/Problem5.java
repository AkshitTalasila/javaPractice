package edu.umass;
import java.util.*;

public class Problem5{

	public static void main(String[] args){

		String[] names = {"Ed", "Bo", "Ann", "Tim", "Carole", "David", "Zoe", "Sam", "Priya", "Max"};
		System.out.println(Arrays.toString(names));
		Arrays.sort(names,(name1,name2)->{

			if(name1.length() == name2.length()){
				
				return name1.compareTo(name2);
			}else{
				
				return name1.length()-name2.length();
			}
		});

		System.out.println(Arrays.toString(names));
		
	}
}
