package com.nt.patterns;

import java.util.Scanner;

public class Pn41_RightAlignedNumberPyramid {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter N: ");
		int n = sc.nextInt();
		char c = 'A';
		char c2 = 'A';

		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n-i ; j++) {
					System.out.print(" ");
				
			}
			for (int j = 1; j <= i ; j++) {
				System.out.print(j);
			
		}
			
			System.out.println();
		}
		
		sc.close();
		
	}
//        1
//      1 2
//    1 2 3
//  1 2 3 4
//1 2 3 4 5

}
//Level 5 — Intermediate Patterns (Q31–Q40)
//These patterns combine multiple sections, symmetry, boundaries and row-column conditions.
//Q31. Right-aligned number pyramid
//      1
//    1 2
//  1 2 3
//1 2 3 4
//1 2 3 4 5
//
//
//Q32. Inverted number pyramid
//1 2 3 4 5
//2 3 4 5
//  3 4 5
//    4 5
//      5
//
//
//Q33. Number hourglass
//1 2 3 4 5
//2 3 4
//  3
//2 3 4
//1 2 3 4 5
//
//
//Q34. Hollow inverted pyramid
//* * * * * * * * *
//*           *
//  *       *
//    *   *
//      *
//
//
//Q35. Hollow butterfly
//*       *
//**     **
//* *   * *
//*  * *  *
//*   *   *
//*  * *  *
//* *   * *
//**     **
//*       *
//
//
//Q36. Sandglass star pattern
//* * * * *
//* * * *
//  * * *
//    * *
//      *
//    * *
//  * * *
//* * * *
//* * * * *
//
//
//Q37. Hollow hourglass
//* * * * *
//*   *
//  *
//*   *
//* * * * *
//
//
//Q38. Right-aligned hollow triangle
//      *
//    **
//  * *
//*  *
//*****
//
//
//Q39. Number X pattern
//1       1
//2   2
//  3
//4   4
//5       5
//
//
//Q40. Hollow diamond with numbers
//      1
//    2   2
//  3       3
//4           4
//5               5
//4           4
//  3       3
//    2   2
//      1
//
//
//Level 6 — Advanced Patterns (Q41–Q50)
//These require more reasoning. Some introduce mathematical formulas, counters and coordinate-based conditions.
//Q41. Pascal's triangle
//      1
//    1   1
//  1   2   1
//1   3   3   1
//1   4   6   4   1
//
//
//Q42. Fibonacci triangle
//1
//1 1
//2 3 5
//8 13 21 34
//55 89 144 233 377
//
//
//Q43. Multiplication triangle
//1
//2 4
//3 6 9
//4 8 12 16
//5 10 15 20 25
//
//
//Q44. Concentric number square
//5 5 5 5 5 5 5 5 5
//5 4 4 4 4 4 4 4 5
//5 4 3 3 3 3 3 4 5
//5 4 3 2 2 2 3 4 5
//5 4 3 2 1 2 3 4 5
//5 4 3 2 2 2 3 4 5
//5 4 3 3 3 3 3 4 5
//5 4 4 4 4 4 4 4 5
//5 5 5 5 5 5 5 5 5
//
//
//Q45. Spiral number square
//1  2  3  4  5
//16 17 18 19 6
//15 24 25 20 7
//14 23 22 21 8
//13 12 11 10 9
//
//
//Q46. Alphabet hourglass
//A B C D E
//B C D
//  C
//B C D
//A B C D E
//
//
//Q47. Hollow number diamond
//      1
//    2   2
//  3       3
//4           4
//5               5
//4           4
//  3       3
//    2   2
//      1
//
//
//Q48. Double hill pattern
//  *       *
//* * *   * * *
//* * * * * * * * *
//
//
//Q49. Numeric butterfly
//1       1
//12     21
//123   321
//12344321
//123   321
//12     21
//1       1
//
//
//Q50. Binary diamond
//      1
//    0 1 0
//  1 0 1 0 1
//0 1 0 1 0 1 0
//1 0 1 0 1 0 1 0 1
//0 1 0 1 0 1 0
//  1 0 1 0 1
//    0 1 0
//      1
//
//
//Level 7 — Challenge Patterns (Q51–Q60)
//These are your final ten. They are intended to develop problem-solving ability beyond standard nested-loop patterns.
//Q51. Rhombus star pattern
//      * * * * *
//    * * * * *
//  * * * * *
//* * * * *
//* * * * *
//
//
//Q52. Hollow rhombus
//      * * * * *
//    *       *
//  *       *
//*       *
//* * * * *
//
//
//Q53. Arrow pattern
//  *
//  **
//*********
//  **
//  *
//
//
//Q54. Number arrow
//  1
//  12
//123456789
//  12
//  1
//
//
//Q55. Hollow double pyramid
//  *       *
// * *     * *
//*   *   *   *
//*     * *     *
//********* *********
//
//
//Q56. Cross diamond
//*       *
//*   *
//  *
//*   *
//*       *
//
//
//Q57. Alphabet butterfly
//A       A
//AB     BA
//ABC   CBA
//ABCDDCBA
//ABC   CBA
//AB     BA
//A       A
//
//
//Q58. Number spiral — larger version
//1  2  3  4  5  6
//20 21 22 23 24 7
//19 32 33 34 25 8
//18 31 36 35 26 9
//17 30 29 28 27 10
//16 15 14 13 12 11
//
//
//Q59. Hollow Pascal-style triangle
//      1
//    1   1
//  1       1
//1           1
//1 1 1 1 1 1 1 1 1
//
//
//Q60. Combined number diamond
//      1
//    2 1 2
//  3 2 1 2 3
//4 3 2 1 2 3 4
//5 4 3 2 1 2 3 4 5
//4 3 2 1 2 3 4
//  3 2 1 2 3
//    2 1 2
//      1
