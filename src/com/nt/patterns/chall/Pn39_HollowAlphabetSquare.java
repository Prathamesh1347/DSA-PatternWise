package com.nt.patterns.chall;

import java.util.Scanner;

public class Pn39_HollowAlphabetSquare {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();

		
		char c2 = 'A';
		char c3 = 'A';
		for (int i = 1; i <= n; i++) {
			char c1 = 'A';
			
			
			for (int j = 1; j <= n; j++) {
				if(i==1|| i == n ) {
					
					System.out.print(c1++);
				}else if(j==1 ) {
					System.out.print(++c2);
				}else if(j==n) {
					System.out.println(++c3);
					
				}else {
					System.out.print(" ");
				}

			}
			
			System.out.println();
		}
		
		sc.close();
	}


}
