package com.leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.

You must write an algorithm that runs in O(n) time.



Example 1:

Input: nums = [100,4,200,1,3,2]
Output: 4
Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
Example 2:

Input: nums = [0,3,7,2,5,8,4,6,0,1]
Output: 9
Example 3:

Input: nums = [1,0,1,2]
Output: 3


Constraints:

0 <= nums.length <= 105
-109 <= nums[i] <= 109
 */
public class P128LongestConsecutiveSequence {
    /*
    Find it predecessor or successor exists and compute the length of subsequence from it.
     */
    public int longestConsecutive(int[] nums) {
        Set<Integer> noSet = new HashSet<>();
        for(int i:nums) {
            noSet.add(i);
        }

        int maxLen = 0;
        for(Integer i: noSet) {
            if(!noSet.contains(i-1)) {
                int k = i;
                int count=0;
                while(noSet.contains(k)) {
                    count++;
                    k=k+1;
                }
                maxLen = Math.max(count,maxLen);
            }
        }
        return maxLen;
    }
}
