package com.demo;

import java.util.Scanner;

public class jacked2D {
	
		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			
			int a[][] = new int[3][];
			a[0]= new int[4];
			a[1]= new int[2];
			a[2]= new int[3];
			
			//i/p
			//Class0
			for(int i=0;i<a.length;i++) {
				
				for(int j=0;j<a[i].length;j++) {
					
			System.out.println("Please enter the marks of class" +i + "student"+j);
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