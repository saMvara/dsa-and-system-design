package com.neel.knowledge_hub.algorithm;

public class FindInMountain {
    /*
     * https://leetcode.com/problems/find-in-mountain-array
     * arr = [0,3,6,10,5,2] => Peak is index[10] => 3
     * Observe that before peak Array increases and after peak Array decreases
     * So this is nothing but 2 sorted arrays, one is ascending sorted before peak and other is descending sorted after peak
     * Solution is to find peak and run order agnostic binary search 2 times, 
     *          one from start to peak and other from peak to end
     */

     public static int[] input = {2, 5, 8, 12, 14, 9, 7, 4, 1};

     public static int peakIndexInMountainArray(int[] arr) {
         int start=0, end = arr.length-1;
         while(start<end) {
             int mid = start + (end-start)/2;
             if(arr[mid+1] > arr[mid]) {
                 start = mid + 1;
             } else end = mid;
         }
         return start;
     }

     public static int orderAgnosticBinarySearch(int[] input, int num, int start, int end) {
        boolean isArraySortedAsc = false;
        if(input[start] < input[end]) isArraySortedAsc = true;

        while(start<=end) {
            int mid = start + (end-start)/2;
            if(input[mid] == num) return mid;

            if(isArraySortedAsc) {
                if(num > input[mid]) start = mid+1;
                else end = mid-1;
            } else {
                if(num > input[mid]) end = mid-1;
                else start = mid+1;
            }
            
        }
        return -1;
     }

     public static int findInMountainArray(int[] input, int target) {
        int peak = peakIndexInMountainArray(input);
        if(input[peak] == target) return peak;
        int index = orderAgnosticBinarySearch(input, target, 0, peak-1);
        if(index == -1) index = orderAgnosticBinarySearch(input, target, peak+1, input.length-1);
        return index;
     }

     public static void main(String[] args) {
        System.out.println("Element in Mountain Array is present at index: " + findInMountainArray(input, 4));
    }
}
