package com.neel.knowledge_hub.algorithm;

public class RichestCustomer {
    /*
     * You are given an m x n integer grid accounts where accounts[i][j] is the amount of money the i​​​​​​​​​​​th​​​​ customer has in the j​​​​​​​​​​​th​​​​ bank. 
     * Return the wealth that the richest customer has.

        A customer's wealth is the amount of money they have in all their bank accounts. 
        The richest customer is the customer that has the maximum wealth.

        This is just a 2D Array where each row is 1 customer and columns in each row represents customer's bank balance in each bank.
        There are m customers and each customer has account in n banks'

        Solution is to get a sum of all columns for each row and return highest sum
     */

     public static int[][] input = {
      {10, 20, 30},
      {10, 20, 40},
      {10, 20, 2}
     }; 

     public static int maxWealth(int[][] input) {
         int maxWealth = 0;
         for(int[] customer: input) {
            int totalWealth = 0;
            for(int balance: customer) {
               totalWealth += balance;
            }

            if(totalWealth > maxWealth) maxWealth = totalWealth;
         }
         return maxWealth;
     }
     public static void main(String[] args) {
         System.out.println("Maximum wealth: " + maxWealth(input));
     }
}
