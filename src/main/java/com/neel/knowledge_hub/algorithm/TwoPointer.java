package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class TwoPointer {
    private static int[] duplicates = {0, 1, 2, 2, 2, 99, 99};
    private static int[] sortedArr1 = {0, 1, 2, 9, 20};
    private static int[] sortedArr2 = {0, 1, 2, 3, 4, 5, 60, 70};
    private static int[] missingNumberArray = {11, 12, 13, 14, 15, 17};


    /*
     * duplicates = {0, 1, 2, 2, 2, 99, 99}
     * In any given array, first element should at least be the only result i.e. even if input is like {2, 2, 2, 2}
     * First element will be as it is. So we can start from second element
     * We can have 2 pointers left and right
     * left pointer will only move if there is any new unique element
     * right pointer will move for each iteration
     * right pointer will check current element with the previous element and if it does not match then its a unique
     * {0, 2, 3, 3, 4, 5}
     * In the beginning both left and right will point to index 1 => element 2
     * left = right = 1
     * arr[right] != arr[right-1] => arr[left] = arr[right] => Move left to next index
     * Since right is part of loop, it will get incremented by 1
     * Arr {0, 2, 3, 3, 4, 5}
     * Now left = right = 2
     * arr[right] != arr[right-1] => arr[left] = arr[right] => Move left to next index
     * Arr {0, 2, 3, 3, 4, 5}
     * Now left = right = 3
     * arr[right] == arr[right - 1] => Do not move left counter, only right gets incremented
     * Now left = 3, right = 4
     * arr[right] != arr[right-1] => arr[left] = arr[right] => Move left to next index
     * Arr {0, 2, 3, 4, 4, 5}
     * Now left = 4, right = 5
     * arr[right] != arr[right-1] => arr[left] = arr[right] => Move left to next index
     * Arr {0, 2, 3, 4, 5, 5}
     * Now left = 5, right = 6. Since right = 6, loop will break
     * Now left will hold the number of unique items, we can just return left
     */
    public static int removeDuplicatesInPlace(int[] input) {
        /* 
        int i = 0;
        for (int j = 1; j < input.length; j++) {
            if(input[i] != input[j]) {
                input[i+1] = input[j];
                i++;
            }
        }
        System.out.println("Array after removing duplicates: " + Arrays.toString(duplicates));
        return i+1;
        */
        int l=1;
        for (int r = 1; r < input.length; r++) {
            if(input[r] != input[r-1]) {
                input[l] = input[r];
                l++;
            }
        }
        System.out.println("Array after removing duplicates: " + Arrays.toString(duplicates));
        return l;
    }

    public static int[] mergeSortedArray(int[] arr1, int[] arr2) {
        int[] sortedArr = new int[arr1.length + arr2.length];
        int i=0, j=0, k=0;
        while(i<arr1.length && j<arr2.length) {
            if(arr1[i]<arr2[j]) {
                sortedArr[k++] = arr1[i++];
            } else {
                sortedArr[k++] = arr2[j++];
            }
        }

        if(i<arr1.length) {
            for (int m = i; m < arr1.length; m++) {
                sortedArr[k++]=arr1[m];
            }
        }

        if(j<arr2.length) {
            for (int m = j; m < arr2.length; m++) {
                sortedArr[k++]=arr2[m];
            }
        }


        System.out.println(Arrays.toString(sortedArr));
        return sortedArr;
    }

    public static int[] rotateArray(int[] input) {
        int i=0, j= input.length-1;
        while(i < j) {
            int temp = input[i];
            input[i] = input[j];
            input[j] = temp;
            i++;
            j--;
        }
        return input;
    }

    public static int missingNumber(int[] input) {
        int j=1;
        for(int i = 0; i < input.length; i++) {
            if(input[j] != input[i]+1) {
                return input[i]+1;
            }
            j++;
        }
        return -1;
    }

    public static void countDuplicates(int[] nums) {
        // Step 1: Find the maximum value in the array to determine the size of the frequency array
        int max = Integer.MIN_VALUE;
        for (int num : nums) {
            if (num > max) {
                max = num;
            }
        }
        
        // Step 2: Create a frequency array with the size of max + 1 (to accommodate the largest value)
        /*
         * If suppose largest number is 100 and if we create array like new int[100] then maximum index will be 99
         * i.e. if we have to count number of 100s in array, then we cannot use num[100] since only num[99] is max
         * hence create an array with size max+1 so that if we have to count number of 100s we can do so as
         * num[100]++ //means num[100]=num[100]+1
         * 
         */
        int[] frequency = new int[max + 1];
        
        // Step 3: Populate the frequency array
        for (int num : nums) {
            frequency[num]++;
        }

        // Step 4: Count and print duplicates
        int duplicateCount = 0;
        System.out.println("Duplicate elements and their counts:");
        for (int i = 0; i < frequency.length; i++) {
            if (frequency[i] > 1) {
                // If frequency is greater than 1, it means it's a duplicate
                System.out.println(i + " occurs " + frequency[i] + " times.");
                duplicateCount++;
            }
        }

        // Step 5: If there are no duplicates, print a message
        if (duplicateCount == 0) {
            System.out.println("No duplicates found.");
        }
    }

    public static void main(String[] args) {
        System.out.println("unique elements: " + removeDuplicatesInPlace(duplicates));
        //System.out.println("sorted Array: " + mergeSortedArray(sortedArr1, sortedArr2));
        //System.out.print("Input Array: " + Arrays.toString(sortedArr2) + "  ========= rotated Array: " + Arrays.toString(rotateArray(sortedArr2)));
        //System.out.println("missing element: " + missingNumber(missingNumberArray));
        //countDuplicates(duplicates);
    }

}
