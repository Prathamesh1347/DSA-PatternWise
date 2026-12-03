package com.nt.num;
public class RomanToInteger {

    public static int romanToInt(String s) {
        int total = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int currentVal = getValue(s.charAt(i));

            // Only compare with the next character if we are NOT at the last index
            if (i < n - 1 && currentVal < getValue(s.charAt(i + 1))) {
                total -= currentVal;
            } else {
                total += currentVal;
            }
        }

        return total;
    }

    private static int getValue(char ch) {
        switch (ch) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("Test 1 (III): " + romanToInt("III"));         // Expected: 3
        System.out.println("Test 2 (XLII): " + romanToInt("XLII"));       // Expected: 42
        System.out.println("Test 3 (LVIII): " + romanToInt("LVIII"));     // Expected: 58
        System.out.println("Test 4 (MCMXCIV): " + romanToInt("MCMXCIV")); // Expected: 1994
    }
}