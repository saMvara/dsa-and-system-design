package com.neel.knowledge_hub.algorithm;

public class LargestPalindrome {

    /*
     * For a given range 1 to N, find product of 2 numbers with the highest palindrome
     * Suppose 1 to 1000, then find product of 2 numbers within 1 to 1000 which will give highest palindrome number
     * 
     */

    public static int largestPalindrome(int limit) {
        int palindrome = -1;
        for(int i=limit; i>1;i--) {
            for(int j=i; j>1; j--) {
                int product = i * j;
                if(checkPalindrome(product) && palindrome < product) {
                    palindrome = product;
                }
            }
        }
        return palindrome;
    }

    public static boolean checkPalindrome(int num) {
        //String approach
        // String str = Integer.toString(num);
        // String reverse = new StringBuilder(str).reverse().toString();
        // return str.equals(reverse);

        //modulus approach
        int originalNum = num;
        int reversedNum = 0;

        while(num != 0) {
            int lastDigit = num % 10;
            reversedNum = reversedNum * 10 + lastDigit;
            num /= 10; 
        }
        return originalNum == reversedNum;
    }


    public static void main(String[] args) {
        System.out.println("Largest palindrome for limit 1000 is: " + largestPalindrome(1000));
    }
}
