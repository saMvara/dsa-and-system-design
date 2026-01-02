package com.neel.knowledge_hub.algorithm;

import java.util.HashMap;
import java.util.Map;

public class SubString {

    public static final String s = "abcdadfghb";


    /*
     * Find max substring which has non repeating characters
     * Suppose str=abcdadfghb, substring with maximum non repeating characters=>dfghb
     */
    public static String maxSubString(String str) {
        int l = 0, r = 0;
        String maxSubString = "";
        Map<Character, Integer> charMap = new HashMap<>();

        while (r < str.length()) {
            char currentChar = str.charAt(r);
            if (charMap.containsKey(currentChar) && charMap.get(currentChar) >= l) {
                l = charMap.get(currentChar) + 1;
            }
            charMap.put(currentChar, r);
            // Check if the current substring is the longest we've seen
            if (r - l + 1 > maxSubString.length()) {
                maxSubString = str.substring(l, r + 1);
            }
            r++;
        }
        return maxSubString;
    }

    public static void main(String[] args) {
        System.out.println(maxSubString(s));
    }

}
