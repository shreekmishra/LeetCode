package com.krish.leetcode;

/**
 * <a href=
 * "https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/description">122.
 * Best Time to Buy and Sell Stock II</a>
 * Calculates the maximum profit that can be achieved by buying and selling
 * stocks multiple times.
 * 
 * <p>
 * First Thought:
 * A brute-force approach would involve using recursion to explore every
 * possible combination of
 * buying and selling, which leads to an exponential time complexity of O(2^n).
 * 
 * <p>
 * Approach:
 * This implementation uses a Peak-Valley approach in a single pass. We track
 * the minimum price
 * (valley) and whenever we encounter a local peak (where the next day's price
 * is lower or it's the
 * last day), we realize the profit by "selling" at that peak and updating the
 * total profit.
 * 
 * <p>
 * Example:
 * Prices: [7, 1, 5, 3, 6, 4]
 * 1. Price drops to 1 (Valley).
 * 2. Price rises to 5, then drops to 3. 5 is a Peak. Profit = 5 - 1 = 4.
 * 3. Price drops to 3 (Valley).
 * 4. Price rises to 6, then drops to 4. 6 is a Peak. Profit = 4 + (6 - 3) = 7.
 * Total Profit: 7.
 * 
 * <p>
 * Complexity:
 * - Time Complexity: O(n), where n is the number of days (length of prices
 * array).
 * - Space Complexity: O(1), as it only requires a constant amount of extra
 * space.
 */

public class MaxProfileCalculator2 {
    public static void main(String[] args) {
        System.out.println("Profit for [1, 2, 3, 4, 5]: " + maxProfile(new int[] { 1, 2, 3, 4, 5 }));
        System.out.println("Profit for [7,1,5,3,6,4]: " + maxProfile(new int[] { 7, 1, 5, 3, 6, 4 }));
    }

    public static int maxProfile(int[] prices) {
        int maxProfit = 0;
        int minPrice = Integer.MAX_VALUE;
        for (int i = 0; i < prices.length; i++) {
            if (i == prices.length - 1 || prices[i] > prices[i + 1]) {
                maxProfit = Math.max(maxProfit, (maxProfit + (prices[i] - minPrice)));
                minPrice = prices[i];
            } else {
                minPrice = Math.min(minPrice, prices[i]);
            }
        }
        return maxProfit;
    }
}
