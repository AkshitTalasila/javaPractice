package edu.umass;
import java.time.Year;
import java.util.*;

public class MainOne{


	public static void main(String[] args){

		List<EmployeeOne> list = new ArrayList<>();
		list.add(new EmployeeOne("Mickey", "Mouse", "06/15/2003"));
		list.add(new EmployeeOne("Minnie", "Mouse", "03/22/2010"));
		list.add(new EmployeeOne("Daffy", "Duck", "11/09/2015"));
		list.add(new EmployeeOne("Goofy", "Dog", "08/01/2023"));
		list.add(new EmployeeOne("Donald", "Duck", "01/30/2012"));
		
		sortList(list,"name");
		System.out.println();
		sortList(list,"year");
	}



	public static void sortList(List<EmployeeOne> list, String sortField){

		int currentYear = Year.now().getValue();

		class MyEmployee{

			private EmployeeOne emp;
			private String fullName;
			private int yearsWorked;

			public MyEmployee(EmployeeOne emp){

				this.emp = emp;
				this.fullName = "" +this.emp.firstName() +" " +this.emp.lastName();
				this.yearsWorked = currentYear - Integer.parseInt(this.emp.hireDate().substring(6));
			}

			public String toString(){

				return(this.fullName +" " +yearsWorked);
			}
		}

		List<MyEmployee> myEmployeeList = new ArrayList<>();
		for(EmployeeOne i : list){

			myEmployeeList.add(new MyEmployee(i));
		}

		Comparator<MyEmployee> comparator = new Comparator<>(){

			public int compare(MyEmployee e1, MyEmployee e2){

				if(sortField.equals("name")){
					
					return e1.fullName.compareTo(e2.fullName);
				}

				return Integer.compare(e1.yearsWorked,e2.yearsWorked);
			}
		};

		myEmployeeList.sort(comparator);
		System.out.println(myEmployeeList);	
	}

}
