package com.leetcode.problems;

public class MergeSortedArray {

    int[] merge(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int m = arr2.length;
        int[] result = new int[n + m];
        int i = 0, j = 0;
        int pos = 0;
        while (i < n  && j < m ) {
            if (arr1[i] < arr2[j]) {
                result[pos] = arr1[i];
                pos++;
                i++;
            } else {
                result[pos] = arr2[j];
                pos++;
                j++;
            }
        }

        while (i < n) {
            result[pos] = arr1[i];
            pos++;
            i++;
        }
        while (j < m ) {
            result[pos] = arr2[j];
            pos++;
            j++;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr1 = new int[]{1, 3, 4, 6, 8};
        int[] arr2 = new int[]{2, 5, 7, 9};
        MergeSortedArray obj = new MergeSortedArray();
        int[] result = obj.merge(arr1, arr2);
        for(int n:result) {
            System.out.println(n);
        }
    }
}
