package com.Encapsulation;

import java.util.Scanner;

public class StudentApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner (System.in);
		Student S =new Student();
		
		// i/p
		System.out.println("Please Enter the student's name:");
		String name = sc.next();
		S.setName(name);
		
		System.out.println("please enter the age of the Student:");
		int age = sc.nextInt();
		S.setAge(age);;
		
		System.out.println("Please Enter the student's gender:");
		String gender = sc.next();
		S.setGender(gender);
		
//		o/p		
		System.out.println("Name : "+S.getName());
		System.out.println("Age :"+S.getAge());
		System.out.println("Gender :"+S.getGender());
	
		sc.close();

	}

}
class Student{
	private String Name;
	private int age;
	private String gender;
	
	public void setName(String n) {
		Name=n;
	}
	public String getName() {
		return Name; 
	}
	public void setAge(int a) {
		age = a;
	}
	public int getAge() {
		return age;
		
	}
	public void setGender(String g) {
		gender = g;
	}
	public String getGender() {
		return gender;
	}
}
