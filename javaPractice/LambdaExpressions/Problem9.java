package edu.umass;
import java.util.*;
import java.util.function.*;

public class Problem9{

	public static void main(String[] args){
		
		String[] products = {"Notebook", "Pen", "Backpack", "Water Bottle", "Headphones"};
		double[] price = {4.99, 1.25, 39.99, 15.50, 89.00};

		String[] prodPrice = helper(products,price,(prod,cost)-> prod +" " +cost);
		for(String i: prodPrice){

			System.out.println(i);
		}
	}


	public static String[] helper(String[] products, double[] price, BiFunction<String,Double,String> ops){
		
		String[] prodPrice = new String[products.length];
		for(int i=0;i<products.length;i++){

			prodPrice[i] = ops.apply(products[i],price[i]);
		}


		return prodPrice;
	}
	
		
}



