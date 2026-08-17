package edu.umass;
import java.util.*;

public class Problem2{


	public static void main(String[] args){

		List<Integer> ids = Arrays.asList(482, 105, 739, 216, 105, 891, 354, 482, 627, 193, 739, 550, 891, 412, 76, 627, 305);
		TreeSet<Integer> idSet = new TreeSet<>(ids);
		System.out.println(idSet);
		System.out.println("First element "+idSet.first());
		System.out.println("Last element "+idSet.last());
	}
}
