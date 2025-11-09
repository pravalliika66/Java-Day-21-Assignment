package com.codegnan.recursion;

import java.util.Scanner;

public class SumofNumbers {

	 // Recursive method to compute sum of first n natural numbers
    public static int sum(int n) {
        // Base case
        if (n == 0) {
            return 0;
        }
        // Recursive call
        return n + sum(n - 1);
    }

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();

	        int result = sum(n);

	        System.out.println(result);	
	}

}
