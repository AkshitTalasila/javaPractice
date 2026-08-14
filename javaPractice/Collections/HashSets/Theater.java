package edu.umass;
import java.util.*;

public class Theater{

	static class Seat implements Comparable<Seat>{

		private String seatNo;
		private boolean isReserved;

		public Seat(char row, int seat){

			String padded = String.format("%03d",seat);
			this.seatNo = Character.toUpperCase(row)+""+padded;
		}

		public String toString(){

			return this.seatNo;
		}

		public int CompareTo(Seat s){

			return this.seatNo.compareTo(s.seatNo);
		}	
	}


	private String theaterName;
	private int seatsPerRow;
	private NavigableSet<Seat> seats;

	public Theater(String theaterName, int noOfRows, int totalSeats){


		this.teaterName = theaterName;
		this.seatsPerRow = (int) totalSeats/noOfRows;
		seats = new TreeSet<>();

		for(int i=0;i<totalSeats;i++){

			char row = 97+(i/seatsPerRow);
			int seat = 1+(i%seatsPerRow);
			seats.add(new Seat(row,seat));
		}
	}


	public void printSeatMap(){

		String seperatorLine = "-".repeat(90);
		System.out.printf("%1$s%n%2$s%n%1$s%n", separatorLine, theatreName);
		

		int index =0;
		for(Seat seat: seats){

			System.out.printf("%s%s ", seat, seat.isReserved? "u/2022" :" ");
			index++;
			if(index%seatsPerRow ==0){

				System.out.println();				
			}
		}

	}

	
}
