package com.neel.knowledge_hub.algorithm;

import java.util.ArrayList;
import java.util.List;

public class CyclicSort {

    /*
     * Any question having numbers from 1 to n and asking to find missing number or duplicates etc
     * think about cyclic sort in this case
     * Also if sort complexity is 0(n) then its a cyclic sort
     * Cyclic sort sorts the array in 1 pass. Condition is that there should be numbers from 1 to n in an unsorted manner
     * For example if we say n=5, array should have numbers from 1 to 5 at any index
     * arr = [5, 1, 3, 2, 4]
     * In a cyclic sort time complexity is O(n) since sorting happens in 1 pass
     * Approach is very simple since there can only by numbers from 1 to n, when this array is sorted, the 0th index will
     * have 1, 1st index will have 2 so on and 4th index will have 5
     * So value = index + 1
     * All we have to do is to check whats the value starting from index 0
     * arr[0]=5, but correct index of 5 is supposed to be 4 i.e. correctIndex=arr[i]-1;/since index starts from 0
     * So 5 will be present at index 4 and so on 1 will be present in index 0
     * arr[i]!=arr[correctIndex]
     * So swap index position with correct index value
     * swap(arr, i, correctIndex)
     * arr=[4, 1, 3, 2, 5]
     * correctIndex=4-1=3
     * arr[i] is still not equal to arr[correctIndex], index of 4 should be arr[i]-1=>4-1=>3, swap 0 and 3 index
     * arr=[2, 1, 3, 4, 5]
     * correctIndex=2-1=1
     * arr[i]!=arr[correctIndex] => swap 0 and 1 index
     * arr=[1, 2, 3, 4, 5]
     * correctIndex=1-1=0
     * Now arr[i] == arr[correctIndex], so break the condition and go to next index
     * If we continue this we will be left with sorted array
     */

    public static int[] input = {1, 3, 4, 2, 2};

    public static void cyclicSort(int[] arr) {
        int i=0;
        while(i<arr.length) {
            int correctIndex = arr[i]-1;//since index starts from 0
            if(arr[i] != arr[correctIndex]) swap(arr, i, correctIndex);
            else i++;
        }
    }

    /*
     * https://leetcode.com/problems/missing-number/description/
     * For integers in range 0 to n, find missing number
     * Example: n=3 arr=[2, 0, 3]. So missing number is 1
     * You should read the question as arr should have numbers from 0 to n
     * If n=3 then any number between 0 and 3 is missing, input given will have arr size of n-1
     * If n=2 then find missing number between 0 and 2, input will be [0, 2] => 1 is missing
     * Using cyclic sort we swap number to their respective correct index but we cannot swap number n
     * i.e. if n=3 and arr=[2, 0, 1] then array will not have 3rd index, so if n==arr[i] then ignore swap
     */
    public static int missingNumber(int[] arr) {
        int i=0;
        while(i<arr.length) {
            int correctIndex = arr[i];
            if(arr[i] < arr.length && arr[i] != arr[correctIndex]) swap(arr, i, correctIndex);
            else i++;
        }
        
        for(int j=0; j<arr.length; j++) {
            if(j != arr[j]) return j;
        }
        return arr.length;
    }

    /*
     * For integers in range 1 to n find missing numbers
     * Do a cyclic sort and where ever index+1 != arr[index] then its a missing number
     * for example: suppose element 4 is missing, 4 will be at index 3 since number 1 starts from index 0
     * if(arr[i]!=i+1) addToList
     */
    public static List<Integer> findMissingNumbers(int[] arr) {
        List<Integer> missingNumbers = new ArrayList<>();
        cyclicSort(arr);
        for(int i=0;i<arr.length;i++) {
            if(i+1 != arr[i]) missingNumbers.add(i+1);
        }
        return missingNumbers;
    }

    /*
     * Find the duplicate number
     * https://leetcode.com/problems/find-the-duplicate-number/description/
     * 
     * 
     */
    public static int findDuplicate(int[] arr) {
        //Another simple way to do this is to do cyclic sort first
        //run another loop to find element which is not at its correct index, that element is duplicate
        int i=0;
        while(i<arr.length) {
            if(arr[i] != i+1) {//proceed to swap only when index value is not correct
                int correctIndex = arr[i]-1;
                if(arr[i] != arr[correctIndex]) swap(arr, i , correctIndex);
                else return arr[i];
            } else i++;
        }
        return -1;
    }

    /*
     * https://leetcode.com/problems/set-mismatch/description/
     * In simple words, all we need to find out is the missing number and duplicate
     * So idea is, if a number is missing, one of the other n numbers is repeated
     * Find the index of missing number which is arr[i] != i+1 
     * Missing number is i+1 and duplicate is arr[i]
     * For example arr after cyclic sort is [1, 2, 2, 4]
     * At index 2, we get that arr[i]!=i+1 => So missing number is i+1 => 2+1 => 3. Duplicate is arr[i] = arr[2] => 2
     */
    public static int[] setMismatch(int[] arr) {
        cyclicSort(arr);

        for(int i=0; i<arr.length;i++) {
            if(arr[i] != i+1) return new int[] {i+1, arr[i]};
        }

        return new int[] {-1, -1};
    }

    /*
     * https://leetcode.com/problems/first-missing-positive/description/
     * arr=[3,4,-1,1] => first missing positive = 2
     * arr=[1,2,0] => first missing positive = 3
     * arr=[5,6,7,8] => first missing positive = 1
     * This question is not straight forward like number is from 1..n or 0..n
     * But intuition is that complexity is 0(n) so cyclic sort can be tried here
     * We have to check for 1..n case and consider missing number
     * Since 1 is first positive we have to ignore swapping for numbers <=0 and numbers > arr.length
     * numbers > arr.length should be ignored since it cannot fit in our sort
     * We have to build our logic such that index 0 will have value 1 and so on, after cyclic sort index where
     * index+1 != arr[index] fails will give us answer
     * 
     * [3,4,-1,1] will become [1,-1,3,4] when sorted using cyclic sort and using ignore conditions mentioned above
     * So the index where number does not match is the result
     * i.e. arr[i]!=i+1 => Missing number is i+1
     * 
     * Suppose arr=[4,1,3,2] then after sort it will become [1,2,3,4] 
     * Here all indexes match and hence none will be returned, final return should be arr.length+1
     * 
     */
    public static int firstMissingPositive(int[] arr) {
        int i=0;
        while(i<arr.length) {
            int correctIndex = arr[i]-1;
            if(arr[i]>0 && arr[i]<=arr.length && arr[i]!=arr[correctIndex]) swap(arr, i, correctIndex);
            else i++;
        }

        for(int j=0;j<arr.length;j++) {
            if(arr[j] != j+1) return j+1;
        }

        return arr.length+1;
    }


    public static void swap(int[] arr, int pos1, int pos2) {
        int temp = arr[pos2];
        arr[pos2]=arr[pos1];
        arr[pos1]=temp;
    }
    
    public static void main(String[] args) {
        //cyclicSort(input);
        //System.out.println("Array after sorting: " + Arrays.toString(input));
        //System.out.println("Missing element in array is: " + missingNumber(new int[] {4, 0, 2, 1}));
        //System.out.println("Missing numbers in array is: " + findMissingNumbers(new int[] {3, 4, 1, 1, 2, 4}));
        //System.out.println("Set mismatch => Missing number and duplicate is: " + Arrays.toString(setMismatch(new int[] {2, 1, 2, 4})));
        System.out.println("First Missing positive in array is: " + firstMissingPositive(new int[] {1, 2, 3, 4}));
    }

}
