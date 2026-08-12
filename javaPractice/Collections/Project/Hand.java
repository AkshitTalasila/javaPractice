package edu.umass;
import java.util.*;
import java.util.function.*;

public class Hand{

	private List<Card> cards;
	private int playerNumber;
	private String ranking;

	public Hand(List<Card> cards, int playerNumber){

		this.cards = cards;
		this.playerNumber = playerNumber;

		Comparator<Card> comp = (Card c1,Card c2)->{

			Integer oneRank = c1.getRank().ordinal();
			Integer twoRank = c2.getRank().ordinal();
			return oneRank.compareTo(twoRank);
		};

		Collections.sort(cards,comp);
		this.rankHand();
	}

	public void rankHand(){

		List<Rank> ranks = new ArrayList<>();
		for(Card c: cards){

			ranks.add(c.getRank());
		}		
	
		int pairsFound =0;
		boolean threeKind = false;
		boolean fourKind = false;
	
		for(Rank rank: Rank.values()){

			int count = Collections.frequency(ranks,rank);
			if(count ==2){
				
				pairsFound++;
			}else if(count ==3){

				threeKind = true;
			}else if(count ==4){

				fourKind = true;
			}
		}	
		
		if(fourKind ==true){

			this.ranking = "FourOfKind";
		}else if((threeKind == true)&&(pairsFound>=1)){
			
			this.ranking = "FullHouse";
		}else if(threeKind ==true){

			this.ranking = "ThreeOfKind";
		}else if(pairsFound ==2){
			
			this.ranking = "TwoPair";
		}else if(pairsFound == 1){

			this.ranking = "OnePair";
		}else{

			ranking = "HighCard";
		}
	}


	public String getRanking(){
		
		return this.ranking;
	}

	public int getPlayerNumber(){

		return this.playerNumber;
	}

}
