package edu.umass;
import java.util.*;

public class Problem7{

	public static void main(String[] args){

		Double[] prices = {12.99, 25.50, 45.99, 19.99, 32.75, 50.00, 67.49, 25.50, 8.99, 39.99, 55.25, 72.00, 20.00, 49.99};
		TreeSet<Double> pricesSet = new TreeSet<>(Arrays.asList(prices));
		
		Random rand = new Random();
		
		double randIntOne = rand.nextDouble(30);
		double randIntTwo = rand.nextDouble(30,100);
		Set<Double> priceRange = new TreeSet<>(pricesSet.subSet(randIntOne,true,randIntTwo,false));
		System.out.println("The subset of prices from "+randIntOne+" to" +randIntTwo);
		System.out.println(priceRange);	
	}

}
