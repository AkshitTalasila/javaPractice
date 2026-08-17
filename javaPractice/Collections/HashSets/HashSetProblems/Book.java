package edu.umass;
import java.util.*;

public class Book{

	private long isbn;
	private String title;

	public Book(long isbn, String title){

		this.title = title;
		this.isbn = isbn;
	}


	@Override
	public boolean equals(Object o){

		if((o == null)||!(o instanceof Book)){

			return false;
		}

		Book book = (Book)o;
			
		return this.isbn == book.isbn;
	}


	@Override 
	public int hashCode(){

		return Objects.hash(this.isbn);
	}


	public static void main(String[] args){

		Set<Book> books = new HashSet<>();

		books.add(new Book(12345L, "The Hobbit"));
		books.add(new Book(67890L, "Harry Potter"));
		books.add(new Book(12345L, "The Hobbit - Second Edition"));
		books.add(new Book(11111L, "Dune"));
		books.add(new Book(67890L, "Harry Potter - New Edition"));

		System.out.println(books);
	}
}
