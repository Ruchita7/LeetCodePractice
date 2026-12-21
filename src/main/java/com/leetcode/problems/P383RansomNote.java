package com.leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.

Each letter in magazine can only be used once in ransomNote.



Example 1:

Input: ransomNote = "a", magazine = "b"
Output: false
Example 2:

Input: ransomNote = "aa", magazine = "ab"
Output: false
Example 3:

Input: ransomNote = "aa", magazine = "aab"
Output: true


Constraints:

1 <= ransomNote.length, magazine.length <= 105
ransomNote and magazine consist of lowercase English letters.
 */
public class P383RansomNote {

    //Use string ASCII values to check
    public boolean canConstruct(String ransomNote, String magazine) {
        int[] magArr = new int[26];
        for(char c:magazine.toCharArray()) {
            magArr[c-'a']++;
        }
        for(char r:ransomNote.toCharArray()) {
            if(magArr[r-'a']>0) {
                magArr[r-'a']--;
            }
            else {
                return false;
            }
        }
        return true;
    }

    //Use hashmap to match
    public boolean canConstructHashmap(String ransomNote, String magazine) {
        Map<Character,Integer> magz = new HashMap<>();

        for(char c:magazine.toCharArray()) {
            magz.put(c, magz.getOrDefault(c,0)+1);
        }
        for(char r:ransomNote.toCharArray()) {
            if(!magz.containsKey(r) || magz.get(r)<=0) {
                return false;
            }
            else {
                magz.put(r, magz.get(r)-1);
            }
        }
        return true;
    }
}
