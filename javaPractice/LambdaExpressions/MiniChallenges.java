package edu.umass;
import java.util.function.*;
import java.util.*;

public class MiniChallenges{

	public static void main(String[] args){

		Consumer<String> printTheParts = s->System.out.println(Arrays.toString(s.split(" ")));
		printTheParts.accept("Hello hi");

		Consumer<String> output = (String source)->{
			
			String out="";
			for(int i = 0;i<source.length();i+=2){

				out += source.charAt(i);
			}

			System.out.println(out);
		};


		output.accept("1234567");
		
		
	
	}
}
