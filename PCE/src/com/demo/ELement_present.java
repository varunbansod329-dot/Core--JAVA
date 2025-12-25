package com.demo;

import java.util.Scanner;

public class ELement_present {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc= new Scanner(System.in);
//		System.out.println("Please enter the number: ");
//		int n =sc.nextInt();
		
		int a[] = {10, 20, 30, 40, 50, 60};
		//input
		System.out.println("Please enter the element: ");
		int n =sc.nextInt();
		boolean found = false;
		int idx=0;
		for(int i=0;i<a.length;i++) {
			if(a[i] == n) {
				found = true;
				idx = i;
				break;
			}
				
		}
		if(found == true) {
			System.out.println("Key is found at index"+idx);
		}
		else {
			System.out.println("key not found.");
		}
		
		
		sc.close();
		
	}

}
