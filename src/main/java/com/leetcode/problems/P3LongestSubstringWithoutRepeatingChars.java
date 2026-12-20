package com.leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
Given a string s, find the length of the longest substring without duplicate characters.



Example 1:

Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
Example 2:

Input: s = "bbbbb"
Output: 1
Explanation: The answer is "b", with the length of 1.
Example 3:

Input: s = "pwwkew"
Output: 3
Explanation: The answer is "wke", with the length of 3.
Notice that the answer must be a substring, "pwke" is a subsequence and not a substring.


Constraints:

0 <= s.length <= 105
s consists of English letters, digits, symbols and spaces.
 */
public class P3LongestSubstringWithoutRepeatingChars {

    //Sliding window solution with hashset at https://www.youtube.com/watch?v=wiGpQwVHdE0
    public int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int len=0,l=0,r;

        for(r=0;r<s.length();r++) {
            while(set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }
            set.add(s.charAt(r));
            len = Math.max(len,r-l+1);
        }
        return len;
    }
}
