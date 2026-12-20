package com.leetcode.problems;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/*
You are given a string s and an integer k. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most k times.

Return the length of the longest substring containing the same letter you can get after performing the above operations.



Example 1:

Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.
Example 2:

Input: s = "AABABBA", k = 1
Output: 4
Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
The substring "BBBB" has the longest repeating letters, which is 4.
There may exists other ways to achieve this answer too.


Constraints:

1 <= s.length <= 105
s consists of only uppercase English letters.
0 <= k <= s.length
 */
public class P424LongestRepeatingCharReplacement {

    /* https://www.youtube.com/watch?v=gqXU1UyA8pk
    Sliding window with frequency map for each window. If freq of largest element - window size exceeds the k value,
    decrement the counter and slide the window.
     */
    public int characterReplacement(String s, int k) {
        int l=0,r,len=0;
        Map<Character,Integer> freq = new HashMap<>();

        for(r=0;r<s.length();r++) {
            int count = freq.getOrDefault(s.charAt(r),0)+1;
            freq.put(s.charAt(r),count);

            while((r-l+1) - Collections.max(freq.values())>k) {
                freq.put(s.charAt(l),freq.get(s.charAt(l))-1);
                l++;
            }
            len = Math.max(len,r-l+1);
        }
        return len;
    }
}
