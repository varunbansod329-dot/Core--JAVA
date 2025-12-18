package com.demo;

import java.util.Scanner;

public class Takinguserinput {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			System.out.println(" Please Enter your name: ");
			String Name = sc.nextLine();
			System.out.println(Name);
			
			System.out.println(" Please enter your age: ");
			int age = sc.nextInt();
			System.out.println(age);
			
			System.out.println(" Please enter your gender: ");
			String Gender = sc.nextLine();
			System.out.println(Gender);
			
			System.out.println(" Please enter your mobile number: ");
			String Mob = sc.nextLine();
			System.out.println(Mob);
			
			System.out.println(" Please enter your Address: ");
			String Add = sc.nextLine();
			System.out.println(Add);
			
			System.out.println(" Please enter your College ID: ");
			int College_ID = sc.nextInt();
			System.out.println(College_ID);
			 
			System.out.println("Please enter your College Name: ");
			String College_name = sc.nextLine();
			System.out.println(College_name);
			
			System.out.println("Please enter your AADHAR Number: ");
			long Aadhar_no = sc.nextLong();
			System.out.println(Aadhar_no);
			
			System.out.println("Please enter your E-mail ID: ");
			String Email = sc.nextLine();
			System.out.println(Email);
			
			//

	}

}
