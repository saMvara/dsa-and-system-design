package com.neel.knowledge_hub.algorithm;

public class PrimeNumber {

    public static boolean isPrime(int num) {
        if(num == 1) return false; //1 is neither prime nor composite
        int m = 2;
        while(m <= Math.sqrt(num)) { //(m*m <= num)
            if( num % m == 0 ) {
                return false;
            }
            else m++;
        }
        return true;
    }

    public static void printPrime(int n) {
        for(int i=2; i<=n; i++) {
            if(isPrime(i)) System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        //System.out.println("Whether 2 is prime: " + isPrime(2));
        System.out.println("All prime numbers in range 100");
        printPrime(100);
    }
}
