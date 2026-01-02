package com.neel.knowledge_hub.algorithm;

public class SearchInRotatedSortedArray {
    /*
     * input[] = {1,2,3,5,7,8,10,11,12}
     * Lets suppose this input is rotated at index 2. Input array will now become
     * input[] = {5,7,8,10,11,12,1,2,3}
     * We have to search for a number in this rotated array
     * Approach will be similar. Find Pivot (index after which rotated array is inserted) search for target before pivot 
     * and after pivot. Here pivot is 12
     * This is neither ascending nor descending array. Its not even a Mountain Array because after Peak, array is again
     * in ascending order
     * We cannot use Mountain Peak logic here since in a Mountain array, after peak array is in decreasing order but
     * here it is not
     * Lets come to scenarios where the mid can be and based on this we need to build our logic.
     * Below cases are possibilities which can occur based on different arrays 
     * input[] = {5,7,8,10,11,12,1,2,3}
     * case 1: mid = 12
     *         At this point input[mid] > input[mid+1]. In a rotated array this scenario will happen only at pivot
     *         if(input[mid] > input[mid+1]) => return mid; //This is the pivot
     *         But while checking this if mid=end then above condition will throw arrayOutOfBounds hence
     *         if(mid<end && input[mid] > input[mid+1]) return mid;
     * case 2: mid = 1
     *         At this point input[mid-1] > input[mid]. In a rotated array this scenario will happen only at pivot
     *         if(input[mid-1] > input[mid]) => return mid-1; //This is the pivot
     *         But while checking this if mid=start then above condition will throw arrayOutOfBounds hence
     *         if(start>mid && input[mid-1] > input[mid]]) return mid-1;
     * case 3: Lets imagine array is pivoted such that input[] = {11, 12, 1, 2, 3, 5, 7, 8, 10}
     *         Now mid will be mid = 3, At this point how do we know whether to move right or left?
     *         For any values of input[] given, if(input[mid]<=input[start]) then all values of mid are after start
     *         For example here, all values after 3 are smaller than 11 hence there is no need to search for pivot after mid
     *         if(mid<=small) end = mid-1;
     * case 4: This will just be an else case with start=mid+1 since this is the only condition remaining  
     */
}
