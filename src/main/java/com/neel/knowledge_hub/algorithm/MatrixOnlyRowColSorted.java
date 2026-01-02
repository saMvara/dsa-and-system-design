package com.neel.knowledge_hub.algorithm;

import java.util.Arrays;

public class MatrixOnlyRowColSorted {

    /*
     * Only row and column sorted matrix is something like
     * {
     *  1 3 5  
     *  2 4 6
     *  7 9 11
     * }
     * So if we hypothetically convert this from 2D array to 1D array then all elements from
     * matrix[0][0] to matrix[row.length-1][column.length-1] will not be sorted like
     * [1 3 5 2 4 6 7 9 11] => This is not a sorted array
     * 
     * But if we look from matrix[0][2] then the number in columns below are greater
     * numbers in row to the left is lesser
     * i.e. if we want to find target 9 for example then if we take start position as matrix[0][2]
     * matrix[0][2] = 5 => 5<9 => means target can exist somewhere in the same column but next row because in the same row 0
     * target cannot exist because all numbers are less than 5 if we look at matrix to the left from matrix[0][2]
     * So increase row as row++;
     * Now matrix[1][2] = 6 => 6<9 => so increase row again since in same row all elements to left will be less than 6
     * Now matrix[2][2] = 11 => Now 11>9 => Means result can lie somewhere to left meaning reduce the column
     * col--;
     * Now matrix[2][1] = 9 => matches the target
     * So the approach is
     * if(matrix[r][c]==target) return int[]{r,c};
     * else if(target>matrix[r][c]) row++;
     * else col--;
     *        
     */

          public static int[][] matrix = {
        {1, 3, 5},
        {2, 4, 6},
        {7, 9, 11}
     };

     public static int[] matrixRowColSortedBinarySearch(int[][] input, int target) {
        int c = input[0].length-1;
        int r=0; 
        
        while(r<input.length && c>0) {
            if(matrix[r][c]==target) return new int[]{r,c};
            else if(target>matrix[r][c]) r++;
            else c--;
        }
        return new int[]{-1,-1};
     }

     public static void main(String[] args) {
        System.out.println("Index of element 12 is: " + Arrays.toString(matrixRowColSortedBinarySearch(matrix, 12)));
     }
}
