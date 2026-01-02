package com.neel.knowledge_hub.algorithm;

public class BinarySearch {
    /*
     * Will work only for sorted arrays
     */
    public static int[] input = {1, 3, 5, 9, 22, 66, 99, 102, 113, 155, 177, 198};
    public static int[] inputDesc = {198, 177, 140, 130, 90, 87, 77, 62, 50, 42, 38, 23, 17, 9};

    public static int binarySearch(int[] input, int num) {
        int start=0, end = input.length-1;
        while(start<=end) {
            int mid = (start+end)/2;//to avoid integer range overflow we can use mid = start + (end-start)/2
            if(input[mid] == num) return mid;
            else if(num<input[mid]) end = mid-1;
            else start = mid+1;
        }
        return -1;
    }

    public static int orderAgnosticBinarySearch(int[] input, int num) {
        int start=0, end = input.length-1;
        boolean isArrayOrderAsc = input[start] < input[end];

        while(start<=end) {
            int mid = (start+end)/2;//to avoid integer range overflow we can use mid = start + (end-start)/2
            if(input[mid] == num) return mid;

            if(isArrayOrderAsc) {
                if(num<input[mid]) end = mid-1;
                else start = mid+1;
            } else {
                if(num>input[mid]) end = mid-1;
                else start = mid+1;
            }
            
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(binarySearch(input, 198));
        System.out.println(orderAgnosticBinarySearch(inputDesc, 50));
    }
}
