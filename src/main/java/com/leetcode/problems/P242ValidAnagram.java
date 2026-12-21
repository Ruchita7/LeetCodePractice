package com.leetcode.problems;

/*
Given two strings s and t, return true if t is an anagram of s, and false otherwise.



Example 1:

Input: s = "anagram", t = "nagaram"

Output: true

Example 2:

Input: s = "rat", t = "car"

Output: false



Constraints:

1 <= s.length, t.length <= 5 * 104
s and t consist of lowercase English letters.


Follow up: What if the inputs contain Unicode characters? How would you adapt your solution to such a case?
 */
public class P242ValidAnagram {

    //Solution can be with hashmap also. Have used ascii range to check if strings have equal character count
    public boolean isAnagram(String s, String t) {
        int[] freq = new int[26];

        if(s.length()!=t.length()) {
            return false;
        }
        for(int i=0;i<s.length();i++) {
            char c = s.charAt(i);
            freq[c-'a']++;
        }

        for(int i=0;i<t.length();i++) {
            char c = t.charAt(i);
            if(freq[c-'a']<=0) return false;
            freq[c-'a']--;
        }
        return true;
    }
}


