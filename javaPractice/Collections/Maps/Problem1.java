package edu.umass;
import java.util.*;

public class Problem1{

	public static void main(String[] args){

		String[] words = {
		    "java", "python", "java", "csharp", "python",
		    "java", "javascript", "csharp", "java", "python",
		    "ruby", "java", "javascript", "python", "ruby"
		};

		Map<String,Integer> wordCounts = new HashMap<>();
		
		for(String word:words){

			int count = wordCounts.getOrDefault(word,0);
			wordCounts.put(word,count+1);
		}

		System.out.println("This is the result of using getOrDefault" +wordCounts);
		
		Map<String,Integer> wordCount = new HashMap<>();
		
		for(String word : words){

			wordCount.merge(word,1,(oldVal,newVal)->(oldVal+newVal));
		}

		System.out.println("This is the result of using merge" +wordCount);
	}
}
