package edu.umass;
import java.util.*;


public class Game{

	private List<Card> cards;
	private int playerCount;
	private int handCount;
	List<Hand> hands;

	public Game(int playerCount, int handCount){

		this.playerCount = playerCount;
		this.handCount = handCount;
		Card card = new Card(null,null);
		cards = card.buildDeck();
		hands = new ArrayList<>();
	}

	public void startPlay(){

		Collections.shuffle(cards);
		Random rand = new Random();
		int cutPoint = rand.nextInt(15,35);
		Collections.rotate(cards,cutPoint);
		this.deal();
		
		for(Hand hand: hands){

			System.out.println(hand);
		}
		
		List<String> strength = List.of(
		
			"HighCard", "OnePair", "TwoPair", "ThreeOfKind", "FullHouse", "FourOfKind"
		);

		Hand winner = hands.get(0);
		
		for (Hand hand : hands) {

       		    if (strength.indexOf(hand.getRanking()) > strength.indexOf(winner.getRanking())) {
	            winner = hand;
        	}
    		System.out.println("Winner: Player " + winner.getPlayerNumber() + " with " + winner.getRanking());
    }

		
		
	}

	public void deal(){

		Card[][] playerCards = new Card[playerCount][handCount];
		int deckIndex =0;
		
		for(int i=0;i<handCount;i++){

			for(int z=0;z<playerCount;z++){

				playerCards[z][i] = cards.get(deckIndex);
				deckIndex++;
			}
		}

		for(int i=0;i<playerCount;i++){
			
			Hand hand = new Hand(Arrays.asList(playerCards[i]),i+2);
			hands.add(hand);
		}
	}
}
