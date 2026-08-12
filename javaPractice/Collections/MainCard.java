package edu.umass;
import java.util.*;

public class MainCard{

	public static void main(String[] args){

		
		Card card = new Card(null, "",0);
		
		List<Card> deck = card.getStandardDeck();
		card.printDeck(deck);
	}
}
