package com.leetcode.problems;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
You are given two integer arrays nums1 and nums2, sorted in non-decreasing order, and two integers m and n, representing the number of elements in nums1 and nums2 respectively.

Merge nums1 and nums2 into a single array sorted in non-decreasing order.

The final sorted array should not be returned by the function, but instead be stored inside the array nums1. To accommodate this, nums1 has a length of m + n, where the first m elements denote the elements that should be merged, and the last n elements are set to 0 and should be ignored. nums2 has a length of n.



Example 1:

Input: nums1 = [1,2,3,0,0,0], m = 3, nums2 = [2,5,6], n = 3
Output: [1,2,2,3,5,6]
Explanation: The arrays we are merging are [1,2,3] and [2,5,6].
The result of the merge is [1,2,2,3,5,6] with the underlined elements coming from nums1.
Example 2:

Input: nums1 = [1], m = 1, nums2 = [], n = 0
Output: [1]
Explanation: The arrays we are merging are [1] and [].
The result of the merge is [1].
Example 3:

Input: nums1 = [0], m = 0, nums2 = [1], n = 1
Output: [1]
Explanation: The arrays we are merging are [] and [1].
The result of the merge is [1].
Note that because m = 0, there are no elements in nums1. The 0 is only there to ensure the merge result can fit in nums1.
 */
public class P88MergeInPlaceSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=m, j=n;
        int p=m+n-1;
        while(i>0 && j>0) {
            if(nums1[i-1]<nums2[j-1]) {
                nums1[p]=nums2[j-1];
                p--;
                j--;
            }
            else {
                nums1[p]=nums1[i-1];
                p--;
                i--;
            }
        }
//fill nums 1 with left over numbers
        while(j>0) {
            nums1[p]=nums2[j-1];
            p--;
            j--;
        }

    }



    public static void main(String[] args) {
        P88MergeInPlaceSortedArray obj = new P88MergeInPlaceSortedArray();
        System.out.println("Enter the array 1 size");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            int n = Integer.parseInt(br.readLine());
            System.out.println("Enter the array 1 elements");
            int[] arr1 = new int[n];
            for (int i = 0; i < n; i++) {
                arr1[i] = Integer.parseInt(br.readLine());
            }
            System.out.println("Enter the array 2 size");
            int m = Integer.parseInt(br.readLine());
            System.out.println("Enter the array 2 elements");
            int[] arr2 = new int[m];
            for (int i = 0; i < m; i++) {
                arr2[i] = Integer.parseInt(br.readLine());
            }
            int[] arrnew = new int[m + n];
            System.arraycopy(arr1, 0, arrnew, 0, n);
            obj.merge(arrnew, n, arr2, m);
            System.out.println("Result:");
            for (int i = 0; i < m + n; i++) {
                System.out.println(arrnew[i]);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
