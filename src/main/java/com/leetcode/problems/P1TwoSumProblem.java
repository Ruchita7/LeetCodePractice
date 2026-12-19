package com.leetcode.problems;


import java.io.*;
import java.util.HashMap;
import java.util.Map;

/*
You are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

You may assume that each input would have exactly one solution, and you may not use the same element twice.

You can return the answer in any order.



Example 1:

Input: nums = [2,7,11,15], target = 9

Output: [0,1]

Explanation:

The sum of nums[0] and nums[1] is 2 + 7 = 9, which equals the target. Therefore, the indices [0, 1] are returned.

Example 2:

Input: nums = [3,2,4], target = 6

Output: [1,2]

Explanation:

The sum of nums[1] and nums[2] is 2 + 4 = 6, which equals the target. Therefore, the indices [1, 2] are returned.

Example 3:

Input: nums = [3,3], target = 6

Output: [0,1]

Explanation:

The sum of nums[0] and nums[1] is 3 + 3 = 6, which equals the target. Therefore, the indices [0, 1] are returned.
 */
public class P1TwoSumProblem {

    /*
     Logic: one pass with a map of value -> index.
     For each nums[i], check whether (target - nums[i]) was already seen.
     If yes, return both indices. Otherwise store nums[i].
     Checking before storing means the same element is never used twice.
     Time O(n), space O(n).
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> numMap = new HashMap<>();
        int[] sum = new int[2];
        for(int i=0;i<nums.length;i++) {

            if(numMap.containsKey(target-nums[i])) {
                sum[0]=i;
                sum[1]=numMap.get(target-nums[i]);
                return sum;
            }
            numMap.put(nums[i],i);


        }
        return sum;
    }

    public static void main(String[] args) {
        P1TwoSumProblem obj = new P1TwoSumProblem();
        System.out.println("Enter the array size");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            int n =  Integer.parseInt(br.readLine());
            System.out.println("Enter the array elements");
            int []arr = new int[n];
            for(int i=0;i<n;i++) {
                arr[i] = Integer.parseInt(br.readLine());
            }
            System.out.println("Enter the sum");
            int sum =  Integer.parseInt(br.readLine());
           int[] result =  obj.twoSum(arr, sum);
            System.out.println("two sum:");
           for(int i=0;i<2;i++) {
               System.out.println(result[i]);
           }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

