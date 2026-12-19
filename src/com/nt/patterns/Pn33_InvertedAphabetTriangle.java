package com.nt.patterns;

import java.util.Scanner;

public class Pn33_InvertedAphabetTriangle {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		for(int i = 1 ; i<=n ; i++) {
			char c = 'A';
			for(int j = 1; j<=n-i+1 ; j++) {
				System.out.print(c++);
				
			}
			
			
			
			System.out.println();
		}
		
		sc.close();
	}


}
