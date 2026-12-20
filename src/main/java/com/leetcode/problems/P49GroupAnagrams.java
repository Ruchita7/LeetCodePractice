package com.leetcode.problems;

import java.util.*;

/*
Given an array of strings strs, group the anagrams together. You can return the answer in any order.



Example 1:

Input: strs = ["eat","tea","tan","ate","nat","bat"]

Output: [["bat"],["nat","tan"],["ate","eat","tea"]]

Explanation:

There is no string in strs that can be rearranged to form "bat".
The strings "nat" and "tan" are anagrams as they can be rearranged to form each other.
The strings "ate", "eat", and "tea" are anagrams as they can be rearranged to form each other.
Example 2:

Input: strs = [""]

Output: [[""]]

Example 3:

Input: strs = ["a"]

Output: [["a"]]



Constraints:

1 <= strs.length <= 104
0 <= strs[i].length <= 100
strs[i] consists of lowercase English letters.
 */
public class P49GroupAnagrams {

    //Use a count array of each character in a string using the character ASCII value and use a hashmap to group
    // same freq strings
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> anagram = new HashMap<>();
        List<String> result = new ArrayList<>();

        for(String s: strs) {
            int[] c = new int[26];

            for(char ch:s.toCharArray()) {
                c[ch-'a']++;
            }
            String str = Arrays.toString(c);
            anagram.computeIfAbsent(str, k-> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(anagram.values());
    }
}
