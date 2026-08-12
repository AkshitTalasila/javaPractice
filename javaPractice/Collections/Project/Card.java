package edu.umass;
import java.util.*;

public record Card(Rank rank, Suit suit){

	public List<Card> buildDeck(){
		
		List<Card> deck = new ArrayList<>();
		Suit[] suits = suit.values();
		Rank[] ranks = rank.values();
		
		for(int i=0;i<suits.length;i++){

			for(int z=0;z<ranks.length;z++){

				deck.add(new Card(ranks[z],suits[i]));
			}

		}
		return deck;
	}	


	public void printDeck(List<Card> deck){

		for(Card card : deck){

			System.out.println(card.rank.toString() +"of " +((char)card.suit.getSuit()));
		}
	}	

	public Rank getRank(){

		return this.rank;
	}
}	
