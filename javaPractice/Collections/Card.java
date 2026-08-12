package edu.umass;
import java.util.*;

public record Card(Suit suit, String face, int rank){

	public  String toString(){

		char symbol = (char) suit.getImage();
		return(face+symbol+"(" +rank +")");
	}

	public  Card getNumericCard(Suit cardSuit, int cardNumber){

		if((cardNumber>=2)&&(cardNumber<=10)){

			return (new Card(cardSuit, ""+cardNumber,cardNumber-2));
		}	

		return null;
	}

	public  Card getFaceCard(Suit cardSuit, char abb){

		String faces = "JQKA";
		int rank =-1;
		if(faces.contains(""+abb)){

			switch(abb){
	
				case 'J':

					rank =9;
					break;
				case 'Q':

					rank = 10;
					break;
				case 'K':

					rank =11;
					break;
				case 'A':
					
					rank = 12;
					break;
				default:

					rank =-1;
					break;
			}
		}

		return(new Card(cardSuit,""+abb,rank));
		
	}


	public  List<Card> getStandardDeck(){

		List<Card> cards = new ArrayList<>(52);

		for(int i=0;i<Suit.values().length;i++){
		
			Suit[] faceCards = Suit.values();
			for(int z=2;z<11;z++){
				
				cards.add(getNumericCard(faceCards[i],z));
			}

			for(int y=0;y<4;y++){
				
				String faces = "JQKA";
				cards.add(getFaceCard(faceCards[i],faces.charAt(y)));
			}
		}

		return cards;
	}

	public  void printDeck(String descriptor, List<Card> deck, int row){

		System.out.println();
		if(descriptor != null){

			System.out.println(descriptor);
		}

		int cardsPerRow = deck.size()/row;
			
		for(int i=0;i<row;i++){

			int start = i*cardsPerRow;
			for(int z=0;z<cardsPerRow;z++){
				
				int index = start+z;			
				System.out.print(deck.get(index)+" ");
			}	
			
			System.out.println();
		}
	}

	public  void printDeck(List<Card> deck){

		this.printDeck("Current Deck", deck, 4);
	}

	
}
