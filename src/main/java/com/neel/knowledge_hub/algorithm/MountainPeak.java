package com.neel.knowledge_hub.algorithm;

public class MountainPeak {

    /*
     * Problem: https://leetcode.com/problems/peak-index-in-a-mountain-array/
     * arr = [0,3,6,10,5,2] => Peak is index[10] => 3
     * Observe that before peak Array increases and after peak Array decreases
     * Approach: Find mid, if mid+1 > mid then start = mid + 1 else end = mid
     * Why end = mid because mid itself can be the peak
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

    public static void main(String[] args) {
        System.out.println("Peak index in Mountain Array is: " + peakIndexInMountainArray(input));
    }

}
