package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class MatrixSorted {

    /*
     * Sorted matrix is something like
     * {
     *  1 2 3  
     *  4 5 6
     *  7 8 9
     * }
     * So if we hypothetically convert this from 2D array to 1D array then all elements from
     * matrix[0][0] to matrix[row.length-1][column.length-1] will be sorted like
     * [1 2 3 4 5 6 7 8 9]
     * 
     * Approach to find target here will be to hypothetically think that matrix is a 1D with start and end as the index
     * i.e. index 0 will be 1 and index 8 will be 9 => Apply binary search between index 0 and 8
     * For this we have to convert index to matrix position like what will be the formula to get row,column of index n
     * Suppose index is n then we can get row and column using
     * row = index/column.length
     * column = index % column.length
     * So for index 6, we can get row and column position as
     * row = 6/3 => 2
     * column = 6%3 => 0
     * matrix[2][0] is the matrix position for index 6
     * 
     * Thats how we can solve this. We have to find mid using start=0 and end=(n*m)-1
     * convert the mid index to matrix position and get number to verify with target
     *       if matrix[r][c] == target => return int[] {r, c}
     *       else if matrix[r][c] < target => start = mid+1
     *      else end = mid-1;
     */

     public static int[][] matrix = {
        {1, 2, 3},
        {4, 5, 6},
        {7, 8, 9}
     };

     public static int[] matrixCompleteSortedBinarySearch(int[][] input, int target) {
        int rows = input.length;
        int cols = input[0].length;
        int start=0; 
        int end=(rows * cols)-1;
        
        while(start<=end) {
            int mid = start + (end-start)/2;
            //convert mid index to matrix position
            int r=mid/cols;
            int c=mid%cols;
            if(matrix[r][c]==target) return new int[]{r,c};
            else if(target>matrix[r][c]) start=mid+1;
            else end=mid-1;
        }
        return new int[]{-1,-1};
     }

     public static void main(String[] args) {
        System.out.println("Index of element 9 is: " + Arrays.toString(matrixCompleteSortedBinarySearch(matrix, 9)));
     }

}
