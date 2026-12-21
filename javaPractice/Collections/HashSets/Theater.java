package edu.umass;
import java.util.*;

public class Theater{


	static class Seat implements Comparable<Seat>{

		private String seatNo;
		private boolean isOccupied;
		
		public Seat(char row,int seat){

			this.seatNo = Character.toUpperCase(row) +String.format("%03d",seat);
		}

	
		public String toString(){

			return(this.seatNo);
		}

		public int compareTo(Seat o){

			return this.seatNo.compareTo(o.seatNo);
		}
	}

	private String theaterName;
	private int seatsPerRow;
	NavigableSet<Seat> seats;
		
	public Theater(String theaterName, int noOfRow, int totalSeatCount){

		this.theaterName = theaterName;
		this.seatsPerRow = (int)totalSeatCount/noOfRow;
		seats = new TreeSet<>();
		for(int i=0;i<totalSeatCount;i++){
			
			int row = i/this.seatsPerRow;
			int seatNumber = i%this.seatsPerRow+1;
			char seatLetter = (char)('A'+row);
			seats.add(new Seat(seatLetter, seatNumber));
		}
	}


	public void printSeatMap(){


		
		int count =0;
		for(Seat s :seats){
		
			if(s.isOccupied){	
				
				System.out.print(s+"^");
			}else{

				System.out.print(s);
			}
			count++;

			if(count%this.seatsPerRow ==0){
		
				System.out.println();
			}else{

				System.out.print(" ");
			}
		}
	}


	public String reserve(char row, int seat){

		Seat check = new Seat(row,seat);
		
		Seat returned = seats.floor(check);
			
		if(returned == null){

			return ("No such Seat Available");
		}else if(!(returned.toString().equals(check.toString()))){

			return("No such seat Available");
		}else if(returned.toString().equals(check.toString())){

			if(returned.isOccupied == true){

				return("Seat is already occupied");
			}else{

				returned.isOccupied = true;
				return("Seat has been Reserved");
			}
		}

		return null;
	}
}
