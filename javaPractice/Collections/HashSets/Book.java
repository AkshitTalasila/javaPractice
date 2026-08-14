package edu.umass;
import java.util.Objects;

public class Book{

	private String title;
	private String author;
	private String year;
		
	public Book(String title, String author, String year){

		this.title = title;
		this.author = author;
		this.year = year;
	}


	public String toString(){

		return("Title:- "+this.title+" ,Author:- "+this.author+" ,Year Published:- "+this.year);
	}

	public boolean equals(Object o){

		if(this == o){

			return true;
		}	
		
		if((o == null)||!(o instanceof Book)){

			return false;
		}
	
		Book book = (Book) o;
		return (this.title.equals(book.title)) &&(this.author.equals(book.author) &&(this.year.equals(book.year)));
	}


	public int hashCode(){

		return Objects.hash(this.author, this.year);
	}
}
