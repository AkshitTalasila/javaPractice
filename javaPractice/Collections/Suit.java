package edu.umass;

public enum Suit{

	CLUB,
	DIAMOND,
	HEART,
	SPADE;

	public int getImage(){

		return switch(this){

			case(CLUB)-> 9827;
			case(DIAMOND)-> 9830;
			case(HEART)-> 9829;
			case(SPADE)-> 9824;
		};
	}
}
