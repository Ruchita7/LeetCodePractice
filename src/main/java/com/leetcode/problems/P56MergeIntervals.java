package com.leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/*
Given an array of intervals where intervals[i] = [starti, endi], merge all overlapping intervals, and return an array of the non-overlapping intervals that cover all the intervals in the input.



Example 1:

Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
Output: [[1,6],[8,10],[15,18]]
Explanation: Since intervals [1,3] and [2,6] overlap, merge them into [1,6].
Example 2:

Input: intervals = [[1,4],[4,5]]
Output: [[1,5]]
Explanation: Intervals [1,4] and [4,5] are considered overlapping.
Example 3:

Input: intervals = [[4,7],[1,4]]
Output: [[1,7]]
Explanation: Intervals [1,4] and [4,7] are considered overlapping.


Constraints:

1 <= intervals.length <= 104
intervals[i].length == 2
0 <= starti <= endi <= 104
 */
public class P56MergeIntervals {

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(intervals[0][0]);
        list.add(intervals[0][1]);
        res.add(list);

        for(int i=1;i<intervals.length;i++) {
            ArrayList<Integer> last = res.getLast();
            int[] curr =  intervals[i];
            if(curr[0]<=last.get(1)) {
                last.set(1,Math.max(curr[1],last.get(1)));
            }
            else {
                ArrayList<Integer> l = new ArrayList<>();
                l.add(curr[0]);
                l.add(curr[1]);
                res.add(l);
            }

        }
        int[][] resultArr = new int[res.size()][2];
        for(int i=0;i<res.size();i++) {
            List<Integer> k= res.get(i);
            resultArr[i][0]=k.get(0);
            resultArr[i][1]=k.get(1);
        }
        return resultArr;
    }
    public int[][] mergeCleanerApproach(int[][] intervals) {
        if (intervals.length == 0) return new int[0][];
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];
        merged.add(current);

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                current[1] = Math.max(current[1], intervals[i][1]);   // overlap: extend
            } else {
                current = intervals[i];                                // gap: start a new one
                merged.add(current);
            }
        }
        return merged.toArray(new int[0][]);
    }
}
