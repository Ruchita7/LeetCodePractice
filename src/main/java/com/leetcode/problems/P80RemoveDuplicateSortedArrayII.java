package com.leetcode.problems;

/*
LeetCode 80. Remove Duplicates from Sorted Array II (Medium)

Given a sorted integer array nums, remove duplicates in place so that each value appears at most
twice. Keep the relative order, and return k, the number of elements kept. The first k positions
of nums must hold the result; what lies beyond k does not matter. Use O(1) extra space.

Example: nums = [1,1,1,2,2,3]  ->  k = 5, nums = [1,1,2,2,3,_]
Example: nums = [0,0,1,1,1,1,2,3,3]  ->  k = 7, nums = [0,0,1,1,2,3,3,_,_]

 */
public class P80RemoveDuplicateSortedArrayII {

    /*
    Pattern: two pointers (read pointer i, write pointer k), in place.
     Logic (my solution): k is the write position, seenNo the current value, freq how many copies
     of it are kept so far.
     - Same value as seenNo: keep it only while freq < 2.
     - New value: keep it and reset freq to 1.
     Time O(n), space O(1).
     */
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int seenNo = nums[0];
        int k = 1;
        int freq = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == seenNo) {
                if (freq < 2) {
                    nums[k] = nums[i];
                    freq++;
                    k++;
                }
            } else {
                nums[k] = nums[i];
                freq = 1;
                seenNo = nums[i];
                k++;
            }
        }
        return k;
    }

    /*
     Logic (shorter version): the array is sorted, so if n equals nums[k - 2] the value already
     appears twice in the kept part. Otherwise keep n. Works for "at most m copies" by using k - m.
     Time O(n), space O(1).
     */
    public int removeDuplicatesShort(int[] nums) {
        int k = 0;
        for (int n : nums) {
            if (k < 2 || n != nums[k - 2]) {
                nums[k++] = n;
            }
        }
        return k;
    }
}
