package com.leetcode.problems;

/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.



Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
Example 2:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.


Constraints:

1 <= prices.length <= 105
0 <= prices[i] <= 104
 */

public class P121BestTimeToBuySellStock {

    /*
     Logic: sliding window with a buy pointer l (lowest price so far) and a sell pointer r.
     - If prices[r] < prices[l], a cheaper buy day is found, so move l = r.
     - Otherwise (including equal prices) update the best profit with prices[r] - prices[l].
     Time O(n), space O(1).
     */
    public int maxProfit(int[] prices) {
        int l=0;
        int maxP=0;
        for(int r=1;r<prices.length;r++) {
            if(prices[r]<prices[l]) {
                l=r;
            }
            else {
                maxP = Math.max(maxP, prices[r]-prices[l]);
            }
        }
        return maxP;
    }
}
