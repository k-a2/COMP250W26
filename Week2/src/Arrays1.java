// Write a method that takes an array of integers as input and returns the largest value in the array.

import java.util.Scanner;

public class Arrays1 {
    public static int largestInt(int[] arr) {
        int maxInt = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maxInt) {
                maxInt = arr[i];
            }
        }
        return maxInt;
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int theArraySize = scn.nextInt();

        int[] theArray = new int[theArraySize];
        for (int i = 0; i < theArray.length; i++) {
            System.out.print("Enter the integer for index " + i + ": ");
            theArray[i] = scn.nextInt();
        }

        System.out.println(largestInt(theArray));
    }
}