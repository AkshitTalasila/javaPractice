package edu.umass;
import java.util.*;

public class Names{

	public static void main(String[] args){

		String[] name = {"Anna", "Bob", "Carole", "David", "Ed"};
		
		Arrays.setAll(name,i-> name[i].toUpperCase());
		for(String i: name){
			
			System.out.println(i);
		}

		Arrays.setAll(name,i-> {

			char[] initial = {'A','B','C','D','E','F'};
			Random rand = new Random();	
			int randomInt = rand.nextInt(initial.length);

			return name[i] += " "+initial[randomInt] +".";
		});

		for(String i: name){
			
			System.out.println(i);
		}

		Arrays.setAll(name, i->{

			String lastName = "";
			String firstName = name[i].substring(0,name[i].indexOf(" "));
			for(int z =firstName.length()-1;z>=0;z--){

				lastName +=firstName.charAt(z);
			}


			return name[i] += " "+lastName;
		});


		for(String i :name){
			
			System.out.println(i);
		}

		ArrayList<String> nameList = new ArrayList<>(Arrays.asList(name));
		nameList.removeIf(i->{
			
			String firstName = i.substring(0,i.indexOf(" "));
			String lastName = i.substring(i.lastIndexOf(" ")+1);

			return(firstName.equals(lastName));
		});

		System.out.println(nameList);

	}
}
