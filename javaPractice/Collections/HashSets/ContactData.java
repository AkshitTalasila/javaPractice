package edu.umass;
import java.util.*;

public class ContactData{

	private static String phoneData = """
       	 Mickey Mouse,5551234567
       	 Minnie Mouse,5559876543
       	 Donald Duck,5552223333
       	 Mickey Mouse,5554445555
       	 Robin Hood,5556667777
       	 Robin Hood,5558889999
       	 Daisy Duck,5551112222
       	 Mickey Mouse,5553334444
       	 Goofy Goof,5556665555
       	 """;

	 private static String emailData = """
            Mickey Mouse,mickey@disney.com
            Minnie Mouse,minnie@disney.com
            Donald Duck,donald@disney.com
            Mickey Mouse,mickey.mouse@disney.com
            Robin Hood,robin@sherwood.com
            Robin Hood,r.hood@sherwood.com
            Daisy Duck,daisy@disney.com
            Mickey Mouse,mmouse@disney.com
            Goofy Goof,goofy@disney.com
            """;
	public List<Contact> getData(String type){
	
		List<Contact> dataList = new ArrayList<>();
	
		if(type.equals("phone")){

			Scanner sc = new Scanner(phoneList);			
		}else{

			Scanner sc = new Scanner(emailList);
		}

		while(sc.hasNext()){

			String line = sc.nextLine();
			List<String> data = Arrays.asList(line.split(","));
			data.replaceAll(String::trim);
			
			if(type.equals("phone")){

				dataList.add(new Contact(data.get(0),Long.parseLong(data.get(1))));	
			}else{

				dataList.add(new Contact(data.get(0),data.get(1)));
			}
		}

		return dataList;
	}
}
