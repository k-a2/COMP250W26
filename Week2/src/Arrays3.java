// Write a method that takes an array as input and returns an array where all the elements have been moved up by one position. The element at the end of the array should end up at the beginning. For example, if the initial array is [2,4,6,8,1,2,3], the program should create a new array: [3,2,4,6,8,1,2]

import java.util.Scanner;
import java.util.Arrays;

public class Arrays3 {
    public static int[] shiftedArray(int[] arr) {
        int[] arrShift = new int[arr.length];

        for (int i = 0; i < arr.length; i++){
            if (i + 1 >= arrShift.length) {
                arrShift[0] = arr[i];
            } else {
                arrShift[i + 1] = arr[i];
            }
        }

        return arrShift;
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

        System.out.println(Arrays.toString(shiftedArray(theArray)));

    }
}
