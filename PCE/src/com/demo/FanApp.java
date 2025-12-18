package com.demo;

public class FanApp {
	
	public static void main(String[] args) {		Fan F1= new Fan();
		System.out.println("Before assigning the values");
		System.out.println(F1.Brand_name);
		System.out.println(F1.GST);
		System.out.println(F1.Colour);
		System.out.println("Afer assigning the values");
		F1.Brand_name = "Havels";
		F1.GST = 1900;
		F1.Colour = "Brown";
		System.out.println(F1.Brand_name);
		System.out.println(F1.GST);
		System.out.println(F1.Colour);
		
		
		

	}
}
