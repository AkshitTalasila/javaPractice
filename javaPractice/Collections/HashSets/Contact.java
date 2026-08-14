package edu.umass;
import java.util.*;

public class Contact{


	private String name;
	private HashSet<String> emails;
	private HashSet<String> phones;
		
	public Contact(String name){

		this(name,null);
	}

	public Contact(String name,String email){

		this(name,email,0);
	}

	public Contact(String name,long phone){

		this(name,null,phone);
	}

	public Contact(String name, String email,long phone){

		emails = new HashSet<>();
		phones = new HashSet<>();
		this.name = name;
		if(email != null){
			
			emails.add(email);
		}

		if(phone>0){
		
			String number = Long.toString(phone);
			number = "("+number.substring(0,3)+")"+" "+number.substring(3,6)+"-"+number.substring(6);
			phones.add(number);
		}
	}


	public String getName(){
		
		return this.name;
	}


	public String toString(){

		return(getName()+" "+emails+" "+phones);
	}

	public Contact mergeContactData(Contact contact){

		Contact newContact = new Contact(contact.getName());
		newContact.emails.addAll(this.emails);
		newContact.emails.addAll(contact.emails);
		newContact.phones.addAll(this.phones);
		newContact.phones.addAll(contact.phones);
		return newContact;
	}
}
