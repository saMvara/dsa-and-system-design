package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class SelectionSort {
    /*
     * input=[5, 2, 4, 3, 1]
     * Approach is to find the largest element in each pass and swap the values
     * for i=0, find index of largest element i.e. 5 and swap it with index array.length-i-1 => 5-0-1 => 4;
     * So for i=0; another loop has to run to find max value from position i=0 to i=4
     * for i=1, swap with array.length-i-1 => 5-1-1 => 3
     * for i=1; loop to find max has to run from i=0 to i=3
     */

     public static int[] input = {5, 2, 4, 3, 1};

     public static void selectionSort(int[] arr) {
        for(int i=0; i<arr.length;i++) {
            int last = arr.length-i-1;
            int maxIndex = findIndexOfHighestVal(arr, last);
            swap(arr, maxIndex, last);
        }
     }

     public static int findIndexOfHighestVal(int[] arr, int last) {
        int max = last;
        for(int i=0;i<=last;i++) {
            if(arr[i] >= arr[max]) max = i;
        }
        return max;
     }

     public static void swap(int[] arr, int pos1, int pos2) {
        int temp = arr[pos2];
        arr[pos2]=arr[pos1];
        arr[pos1]=temp;
    }

    public static void main(String[] args) {
        selectionSort(input);
        System.out.println("Array after sorting: " + Arrays.toString(input));
    }

}
