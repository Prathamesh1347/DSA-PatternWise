package com.nt.patterns;

import java.util.Scanner;

public class Pn23_RepetedDescNumTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		
		for(int i = 1 ; i<=n ; i++) {
			for(int j = i; j>= 1 ; j--) {
				System.out.print(j);
			}
			
			System.out.println();
		}
		sc.close();
	}
//	Enter N: 
//		5
	
//		1
//		21
//		321
//		4321
//		54321

		

}
