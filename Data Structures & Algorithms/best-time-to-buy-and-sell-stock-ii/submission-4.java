class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;

        if (prices.length == 1) {
            return profit;
        }

        for (int i = 1; i < prices.length; i++) {
            if (prices[i - 1] < prices[i]) {
                profit += prices[i] - prices[i - 1];
            }
        }

        return profit;
    }
}