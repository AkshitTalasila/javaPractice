package edu.umass;
import java.util.*;

public class Main{

	public static void main(String[] args){

		Card card = new Card(null,null);
		List<Card> deck = card.buildDeck();	
		card.printDeck(deck);
	}
}
