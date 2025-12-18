package com.demo;

public class StudentApp {
	String Name;
	int age;
	String gender;
	
void study() {
	System.out.println("student is studying.");
}
	public static void main(String[] args) {
	Student S1 = new Student();
	System.out.println("Before asssinging the values ");
	System.out.println(S1.Name);
	System.out.println(S1.age);
	System.out.println(S1.gender);
	
	
	System.out.println("After assigning the values ");
	S1.Name = "Varun";
	S1.age = 21;
	S1.gender = "Male";
	System.out.println(S1.Name);
	System.out.println(S1.age);
	System.out.println(S1.gender);
	
	
	S1.study();
	

	}

}
