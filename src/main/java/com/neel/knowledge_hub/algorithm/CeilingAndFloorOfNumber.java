package com.neel.knowledge_hub.algorithm;

public class CeilingAndFloorOfNumber {
    /*
     * ceiling is the smallest element in the array which is greater than or equal to target
     * arr = {1, 3, 7, 19, 27, 55, 69, 71}
     * ceiling of 4 = 7
     * ceiling of 19 = 19
     * ceiling of 30 = 55
     * Approach is to use binary search most of the times when we have sorted array
     * Here I just have to get a subset of array which is greater than or equal to target
     * If target is 20 for example, then I have to get part of array {27, 55, 69, 71} and then check smallest number in that
     * 
     * floor is the highest element in the array which is lesser than or equal to target
     * arr = {1, 3, 7, 19, 27, 55, 69, 71}
     * floor of 8 = 7
     * floor of 19 = 19
     * floor of 26 = 19
     * floor of 68 = 55
     */

     public static int[] input = {1, 3, 7, 19, 27, 55, 69, 71};

     public static int findCeiling(int[] arr, int target) {
        //If target is larger than largest element in array i.e. it is not present in array range then return -1
        if(target > arr[arr.length -1]) {
            return -1;
        } 
        int start = 0, end = arr.length-1, mid = 0;
        while(start<=end) {
            mid = start + (end-start)/2;
            if(arr[mid] == target) return mid;
            else if (arr[mid] < target) start = mid+1;
            else end = mid-1;
        }
        return input[start];
     }

     public static int findFloor(int[] arr, int target) {
      //If target is smaller than smallest element in array i.e. it is not present in array range then return -1
      if(target < arr[0]) {
         return -1;
         } 
        int start = 0, end = arr.length-1, mid = 0;
        while(start<=end) {
            mid = start + (end-start)/2;
            if(arr[mid] == target) return mid;
            else if (arr[mid] < target) start = mid+1;
            else end = mid-1;
        }
        return input[end];
     }

     public static void main(String[] args) {
      /*
       * elements not present in range for ceiling and floor
       * input = {1, 3, 7, 19, 27, 55, 69, 71}
       * System.out.println("Ceiling of number: " + findCeiling(input, 100));
       * System.out.println("Floor of number: " + findFloor(input, 0));
       */
        System.out.println("Ceiling of number: " + findCeiling(input, 70));
        System.out.println("Floor of number: " + findFloor(input, 20));
     }
}
