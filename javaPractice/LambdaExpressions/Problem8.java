package edu.umass;
import java.util.*;
import java.util.function.*;

public class Problem8{
	
	public static void getRandomString(Supplier<String> rand){
	
		for(int i=0;i<5;i++){
			
			System.out.println(rand.get());
		}	
	}
	
	public static String getRandomWords(){
		
		String chars = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
		Random rand = new Random();
		StringBuilder sb = new StringBuilder(4);
		for(int i=0;i<4;i++){
			
			sb.append(chars.charAt(rand.nextInt(25)));
		}

		return sb.toString();
	}

	public static void main(String[] args){
		
		getRandomString(()->(getRandomWords()));
	}
}
