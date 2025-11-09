package com.codegnan.recursion;

import java.util.Scanner;

public class SumArray {
	 // Recursive function to sum array elements
    public static int sumArray(int[] arr, int n) {
        // Base case: No elements
        if (n == 0) {
            return 0;
        }
        // Recursive step: last element + sum of previous
        return arr[n - 1] + sumArray(arr, n - 1);
    }

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // array size
        int[] arr = new int[n];

        // Read elements
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Call recursive method
        int result = sumArray(arr, n);

        // Output result
        System.out.println(result);	
	}

}
