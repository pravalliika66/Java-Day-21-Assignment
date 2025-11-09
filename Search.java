package com.codegnan.recursion;

import java.util.Scanner;

public class Search {
	 public static boolean search(int[] arr, int n, int target) {
	        // Base case: no elements left
	        if (n == 0) {
	            return false;
	        }
	        // Check last element
	        if (arr[n - 1] == target) {
	            return true;
	        }
	        // Recursive call on remaining elements
	        return search(arr, n - 1, target);
	    }
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // array size
        int[] arr = new int[n];

        // input array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        // call recursive search
        boolean result = search(arr, n, target);

        // output
        if (result) {
            System.out.println("found");
        } else {
            System.out.println("not found");
        }
	}

}
