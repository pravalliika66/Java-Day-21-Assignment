package com.codegnan.recursion;

import java.util.Scanner;

public class ReverseArray {
	 // Recursive method to reverse array
    public static void reverseArray(int[] arr, int left, int right) {
        // Base case
        if (left >= right) {
            return;
        }
        // Swap elements
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        // Recursive call
        reverseArray(arr, left + 1, right - 1);
    }
	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        int n = sc.nextInt();
	        int[] arr = new int[n];

	        // Read array
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Reverse array using recursion
	        reverseArray(arr, 0, n - 1);

	        // Print reversed array
	        for (int i = 0; i < n; i++) {
	            System.out.print(arr[i]);
	            if (i < n - 1) System.out.print(" ");
	        }
	}

}
