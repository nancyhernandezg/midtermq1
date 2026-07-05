package com.hcc.javaapp;
import java.util.Scanner;
public class midtermq1 {
	
		public static void main(String[] args) {
			Scanner input = new Scanner(System.in);
				
			System.out.print("How many oz of milk the child drank ? ");
			double milkAmount = input.nextDouble();
				
			if (milkAmount >= 6) {
				System.out.println("Baby will sleep well for 5 hours");
			} else {
				System.out.println("Baby will not slepp well. So be prepared");
			}
				
			input.close();
		}
	}

