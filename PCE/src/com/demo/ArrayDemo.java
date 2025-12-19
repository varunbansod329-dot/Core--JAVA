package com.demo;

import java.util.Scanner;

public class ArrayDemo {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the no. of students present in class.:");
		int n= sc.nextInt();
		//Array
	int Marks[] = new int[n];
	
	for(int i=0;i<Marks.length;i++) {
		System.out.println(" Please Enter your student: "+i);
		Marks[i] = sc.nextInt();
	}
	//Marks[0] = sc.nextInt();
	//System.out.println(" Please Enter your Marks1: ");
	//System.out.println(" Please Enter your Marks2: ");
	//Marks[1] = sc.nextInt();
	//System.out.println(" Please Enter your Marks3: ");
	//Marks[2] = sc.nextInt();
	//System.out.println(" Please Enter your Marks4: ");
	//Marks[3] = sc.nextInt();
	//System.out.println(" Please Enter your Marks5: ");
	//Marks[4] = sc.nextInt();
			
					//o/p
	for(int i=0;i<Marks.length;i++) {
		System.out.print(Marks[i]+" ");
	}
	//System.out.print(Marks[0]+" ");
	//System.out.print(Marks[1]+" ");
	//System.out.print(Marks[2]+" ");
	//System.out.print(Marks[3]+" ");
	//System.out.print(Marks[4]+" ");
	}

}
