package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class EvenDigit {
    public static int[] input = {0, 22, 999, 7777, 5};

    public static int countEvenDigits(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (isEven(num))
                count++;
        }
        return count;
    }

    private static boolean isEven(int num) {
        //int count = countDigits(num);
        int count = countDigitsUsingLog(num);

        return count % 2 == 0;
    }

    private static int countDigits(int num) {
        //If input itself is 0 then 0%2 == 0 will be true but 0 is not a even digit. So return count as 1
        if(num == 0) return 1;

        //If input number is negative make it positive
        if(num < 0) num = num * -1;

        int count = 0;
        while(num > 0) {
            num = num/10;
            count++;
        }
        return count;
    }

    private static int countDigitsUsingLog(int num) {
        if(num == 0) return 1;
        //log10 means number of times to be multiplied by 10 to get that number
        //For example, log10 of 100 = 2 i.e. 10 * 10 (10 to the power of 2), log 10 of 1000 = 3 i.e. 10 * 10 * 10 
        //Number of digits is (log10 of that number + 1)
        return (int) Math.log10(num) + 1;
    }

    public static void main(String[] args) {

        System.out.println("Number of even digits in array " + Arrays.toString(input) + " => " + countEvenDigits(input));
    }
}
