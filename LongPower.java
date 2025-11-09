package com.codegnan.recursion;

import java.util.Scanner;

public class LongPower {
	
	 // Recursive method to compute x^n
    public static long power(long x, long n) {
        // Base case
        if (n == 0) {
            return 1;
        }
        // Recursive call
        return x * power(x, n - 1);
    }

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        long x = sc.nextLong();
	        long n = sc.nextLong();

	        long result = power(x, n);

	        System.out.println(result);
	}

}
