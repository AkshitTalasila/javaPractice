package edu.umass;
import java.util.*;

public class Problem2{

	public static void main(String[] args){
	
		String[] words = {
		    "listen", "silent", "enlist",
		    "evil", "vile", "live",
		    "dusty", "study",
		    "save", "vase",
		    "angel", "glean", "angle",
		    "rat", "tar", "art",
		    "hello", "world"
		};

		Map<String,List<String>> wordCount = new HashMap<>();
		
		for(String word: words){

			char[] wordArray = word.toCharArray();
			Arrays.sort(wordArray);
			
			String key = new String(wordArray);
			
			wordCount.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
		}

		System.out.println(wordCount);
	}
}
