package com.codegnan.recursion;

import java.util.Scanner;

public class Fibonacci {

	 // Recursive method to compute nth Fibonacci number
    public static long fibonacci(int n) {
        // Base cases
        if (n == 0) return 0;
        if (n == 1) return 1;

        // Recursive call
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
	public static void main(String[] args) {
		
		 Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt();

	        long result = fibonacci(n);

	        System.out.println(result);
	        
	}

}
