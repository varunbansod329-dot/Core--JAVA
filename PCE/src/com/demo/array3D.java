package com.demo;

import java.util.Scanner;

public class array3D {

	public static void main(String[] args) {
		 Scanner sc= new Scanner(System.in);
		 System.out.println("Enter number of colleges: ");
		 int m=sc.nextInt();
		 System.out.println("Enter number of classes: ");
		 int n=sc.nextInt();
		 System.out.println("Enter number of students: ");
		 int o=sc.nextInt();
		int a[][][]=new int[m][n][o];
		
		// input
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				for(int k=0;k<a[i][j].length;k++) {
					System.out.println("Enter marks for college" + i + ", class " + j + ", student"+k +":");
					a[i][j][k]=sc.nextInt();
				}
			}
		}
			//output
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a[i].length;j++) {
				for(int k=0;k<a[i][j].length;k++) {
					System.out.print(a[i][j][k]+" ");
						
					}
				}
					
			System.out.println();
					
			}
		sc.close();
		}
	}


