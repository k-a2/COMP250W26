// Write a method that takes a positive integer n as input and returns an array containing the first n primes

import java.util.Scanner;
import java.util.Arrays;

public class Arrays2 {

    public static boolean isPrime(int isPrimeNum) {
        for (int i = 2; i <= Math.sqrt(isPrimeNum); i++){
            if (isPrimeNum % i == 0){
                return false;
            }
        }
        return true;
    }

    public static boolean numExists(int[] arr, int exister) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == exister) {
                return true;
            }
        }
        return false;
    }

    public static int[] nPrimes(int n) {
        int[] primes = new int[n];

        for (int i = 0; i < primes.length; i++){
            int numCandidate = 2;
            while (true) {
                if (isPrime(numCandidate) == true && numExists(primes, numCandidate) == false){
                    primes[i] = numCandidate;
                    break;
                }
               numCandidate++;
            }
        }

        return primes;
    } 
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        System.out.print("Enter the value n: ");
        int numPrimes = scn.nextInt();

        System.out.println(Arrays.toString(nPrimes(numPrimes)));
    }
}
