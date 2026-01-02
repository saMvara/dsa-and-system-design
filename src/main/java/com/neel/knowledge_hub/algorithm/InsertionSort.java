package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class InsertionSort {
    /*
     * input [5,3,4,2,1] 
     * Insertion Sort approach
     * when i=0, j will be 1 i.e. for a value of i, j will be i+1
     * For each value of j, compare jth element to the left and if element to the left is larger than swap else break
     * For an array size of n, number of i runs required are n-1
     * 
     * In Bubble sort, after each pass, largest element would have gone to right and then second right and so on
     * In Insertion sort, after each pass, elements from 0th index would be sorted until (i+1)th i.e. jth index
     * Insertion sort takes lesser comparisions than bubble sort since left comparisions can be breaked if element to 
     * less is smaller
     * 
     * Insertion sort is recommended when array size is smaller. In fact when sorting a larger array using recursion,
     * larger arrays are broken to smaller chunks and those smaller arrays are sorted using selection sort
     */

     public static int[] input = {-5, 4, -3, 2, 1};

     public static void insertionSort(int[] arr) {
        for(int i=0; i<arr.length-1;i++) {
            for(int j=i+1;j>0;j--) {
                if(arr[j-1]>arr[j]) swap(arr, j-1, j);
                else break;
            }
        }
     }

     public static void swap(int[] arr, int pos1, int pos2) {
        int temp = arr[pos2];
        arr[pos2]=arr[pos1];
        arr[pos1]=temp;
    }

    public static void main(String[] args) {
        insertionSort(input);
        System.out.println("Array after sorting: " + Arrays.toString(input));
    }

}
