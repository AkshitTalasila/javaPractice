package edu.umass;
import java.util.*;

public class BookStore{

	public static void main(String[] args){

		Set<Book> booksInStock = new HashSet<>();
		booksInStock.add(new Book("The Hobbit", "J.R.R. Tolkien","1934"));
		booksInStock.add(new Book("1984", "George Orwell", "1949"));
		booksInStock.add(new Book("The Hobbit", "J.R.R. Tolkien", "1934"));
		booksInStock.add(new Book("Dune", "Frank Herbert", "1965"));
		booksInStock.add(new Book("1984", "George Orwell","1949"));

		System.out.println(booksInStock);

		/* In this problem, the set accepts duplicates becasue the defualt equals method considers them different objects in memory even though they contain the same contents, and the hashCode method is also not Overriden */

	}
}
