package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class BubbleSort {
/*
 * Input = [6,3,5,2,1]
 * In Bubble Sort there will be a main loop and an inner loop, sorting happens in the inner loop.
 * n=arrayLength=5
 * Outer loop will execute for n-1 times since there is no need to sort the last remaining(0th index) element
 * Inner loop will execute for n-i times for each value of i, this is because for first iteration of i, largest value will
 * be placed at the end, that means for i=0, largest number in array will be placed at input[n-1]
 * Now since already largest element is at the end, there is no need to compare this last element in further steps
 * So j will run until (length-i), for example if i=2, then  will be j<(5-2)=> j<3 => 2 times
 * Also for any iteration of i, if j is not swapped that means array is already sorted. So we can check this condition
 * and end the sort
 */
    public static int[] input = {5, 4, 3, 2, 1};

    public static void bubbleSort(int[] arr) {
        boolean swapped = false;
        for(int i=0;i<arr.length;i++) {
            for(int j=1;j<arr.length-i;j++) {
                if(arr[j-1]>arr[j]) {
                    swap(arr, j-1, j);
                    swapped = true;
                }
            }
            if(!swapped) break;
            swapped=false;
        }
    }

    public static void swap(int[] arr, int pos1, int pos2) {
        int temp = arr[pos2];
        arr[pos2]=arr[pos1];
        arr[pos1]=temp;
    }


    public static void main(String[] args) {;
        bubbleSort(input);
        System.out.println("Array after sorting: " + Arrays.toString(input));
    }
}
