package edu.umass;

public enum Suit{

	CLUBS,
	DIAMONDS,
	HEARTS,
	SPADES;
	
	public int getSuit(){

		switch(this){

			case CLUBS:
				
				return 9827;	
			case DIAMONDS:

				return 9830;
			case HEARTS:
			
				return 9829;
			case SPADES:
			
				return 9824;
			default:
				
				return -1;
		}
	}
}
