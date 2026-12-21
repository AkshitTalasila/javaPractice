package edu.umass;

public class MainTest{


	public static void main(String[] args){

		Theater theater = new Theater("AMC",10,10);
		theater.printSeatMap();
		System.out.println();
		System.out.println(theater.reserve('A',001));
		theater.printSeatMap();
		System.out.println(theater.reserve('A',001));
	}
}
