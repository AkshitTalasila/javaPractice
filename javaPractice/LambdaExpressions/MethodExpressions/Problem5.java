package edu.umass;
import java.util.*;
import java.util.function.*;

public class Problem5{

	public static void main(String[] args){
		
		Supplier<Point> point = Point::new;
		
		List<Point> points = new ArrayList<>();
		for(int i =0;i<5;i++){

			points.add(point.get());
		} 

		System.out.println(points);

		BiFunction<Integer,Integer,Point> coords = Point::new;

		Random rand = new Random();
		int[] x = new int[5];
		int[] y = new int[5];
	
		for(int i =0;i<5;i++){
			
			x[i] = rand.nextInt(100);
			y[i] = rand.nextInt(100);
			points.add(coords.apply(x[i],y[i]));
		}	
		
		System.out.println(points);
	}
}
