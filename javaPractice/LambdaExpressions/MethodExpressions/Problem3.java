package edu.umass;
import java.util.function.*;

public class Problem3{

	public static void main(String[] args){

		StringBuilder sb = new StringBuilder(" THis is a stringBuilder type of variable");
		Supplier<String> printText = sb::toString;
		print(printText);	
		sb = new StringBuilder("This is a new stirng Builder");
		String text = sb.toString();
		Predicate<String> check = text::startsWith;
		System.out.println(check.test(" "));
	}
		
	public static void print(Supplier<String> printText){

		System.out.println(printText.get());
	}
}
