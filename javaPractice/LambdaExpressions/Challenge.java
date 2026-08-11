package edu.umass;
import java.util.*;

public class Challenge{

	public static void main(String[] args){

		String[] names = {"aNnA", "boB", "carole", "dAvId", "emily", "fRaNk", "hAnNaH", "george"};
		List<String> nameList= new ArrayList<>(Arrays.asList(names));
		System.out.println(nameList);	
		nameList.forEach(i-> nameList.set(nameList.indexOf(i),i.toUpperCase()));
		System.out.println(nameList);	

		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		Random rand = new Random();
		nameList.forEach(i-> {

			int index = nameList.indexOf(i);
			char initial = characters.charAt(rand.nextInt(25));
			nameList.set(index, i +" " +initial+".");
		});

		System.out.println(nameList);
		
		nameList.forEach(i-> {
		
			int index = nameList.indexOf(i);
			String reversed = "";
			for(int z =i.indexOf(" ")-1;z>=0;z--){

				reversed+= i.charAt(z);	
			}
			
			nameList.set(nameList.indexOf(i), i+" " +reversed);
		});

		System.out.println(nameList);

		nameList.removeIf(i-> {

			String firstName = i.substring(0,i.indexOf(" "));
			String lastName = i.substring(i.lastIndexOf(" ")+1);
			
			if(firstName.equals(lastName)){

				return true;
			}

			return false;
		});

		System.out.println(nameList);
	}
}
