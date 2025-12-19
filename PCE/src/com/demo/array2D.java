package com.demo;

import java.util.Scanner;

public class array2D{
	
	public static void main(String[] args) {
		
		 int m,n;
		 
		 Scanner sc= new Scanner(System.in);
		 System.out.println("Enter size of class:");
		 m=sc.nextInt();
		 System.out.println("Enter size of students:");
		 n=sc.nextInt();

		int a[][] = new int[m][n];
		
		
		//i/p
		//Class0
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				
				System.out.println("Enter marks for Class " + i + ", Student " + j + ":");

		a[i][j]=sc.nextInt();
				}
			}
					//o/p
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				System.out.print(a[i][j]+" ");
				
			}
			System.out.println();
		}
		sc.close();
	}

}
