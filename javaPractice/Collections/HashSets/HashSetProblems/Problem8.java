package edu.umass;
import java.util.*;

public class Problem8{

	
	public static boolean inSet(Set<String> s, String check){

		return s.contains(check);
	}

	public static void main(String[] args){

		List<String> usernames = Arrays.asList("akshit", "john123", "sarah_dev", "mike2025", "emma01", "alexsmith", "david99", "jordan23", "olivia_dev", "chris456", "ryan2008", "sophia22", "daniel_7", "mia123", "noah_dev");

	
		Set<String> userSet = new HashSet<>(usernames);
		System.out.println(inSet(userSet,"aksh"));
	}
}
