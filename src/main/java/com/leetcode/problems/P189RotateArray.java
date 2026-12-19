package com.leetcode.problems;

/*
Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.



Example 1:

Input: nums = [1,2,3,4,5,6,7], k = 3
Output: [5,6,7,1,2,3,4]
Explanation:
rotate 1 steps to the right: [7,1,2,3,4,5,6]
rotate 2 steps to the right: [6,7,1,2,3,4,5]
rotate 3 steps to the right: [5,6,7,1,2,3,4]
Example 2:

Input: nums = [-1,-100,3,99], k = 2
Output: [3,99,-1,-100]
Explanation:
rotate 1 steps to the right: [99,-1,-100,3]
rotate 2 steps to the right: [3,99,-1,-100]


Constraints:

1 <= nums.length <= 105
-231 <= nums[i] <= 231 - 1
0 <= k <= 105


Follow up:

Try to come up with as many solutions as you can. There are at least three different ways to solve this problem.
Could you do it in-place with O(1) extra space?
 */
public class P189RotateArray {


    private void reverse(int[] arr,int i, int j) {
        while(i<j) {
            int temp= arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
    //3 reverses,0(1) space. Reverse entire array. reverse k-1 and then k to n array
    public void rotate(int[] nums, int k) {
        int i=0;
        int j= nums.length-1;
        int n= nums.length;
        reverse(nums,i,j);
        k=k%n;
        reverse(nums,0,k-1);
        reverse(nums,k,n-1);

    }


    //Space Complexity O(n)
    public void rotateWithAdditionalArray(int[] nums, int k) {
        int[] arr = new int[nums.length];
        int n = nums.length;
        if(n==1) {return;}
        k=k%n;
        for(int i=0;i<nums.length;i++) {
            if((i+k)<=n-1) {
                arr[i+k]=nums[i];
            }
            else {
                arr[(i+k)%n]=nums[i];
            }
        }
        System.arraycopy(arr, 0, nums, 0, n);
    }
}
