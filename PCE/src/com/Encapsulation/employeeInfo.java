package com.Encapsulation;

public class employeeInfo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
					//I/P
		Employee E = new Employee(220100793, "Varun Bansod", 50000);
		
					//O/P
		System.out.println(E.getId());
		System.out.println(E.getName());
		System.out.println(E.getSalary());
		

	}

}
class Employee {
	private long id;
	private String name;
	private int salary;
	
	public Employee(long i,String n, int s) {
		name = n;
		id = i;
		salary = s;
	}
	
	public String getName() {
		return name;
		
	}
	public long getId() {
		return id;
		
	}
	public int getSalary() {
		return salary;
		
	}
	
}