package edu.umass;
import java.util.*;

public class Problem1{

	public static void main(String[] args){
	
		List<String> emails = new ArrayList<>(Arrays.asList("akshit@gmail.com", "John@gmail.com", "sarah@yahoo.com", "AKSHIT@gmail.com", "mike@outlook.com", "john@gmail.com", "Sarah@yahoo.com", "emma@gmail.com", "mike@outlook.com", "alex@yahoo.com", "emma@gmail.com", "david@outlook.com"));

		Set<String> emailSet = new HashSet<>();
		
		for(String email:emails){

			String normal = email.toLowerCase();
			
			if(!(emailSet.add(normal))){

				System.out.println("Duplicate:- "+normal);
			}
		}	

	}
}
