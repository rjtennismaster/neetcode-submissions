class Solution {
    int[] memo;
    int[] cost;
    /*
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        memo = new int[n + 1];
        this.cost = cost;

        Arrays.fill(memo, -1);
        return minCost(n);
    }

    private int minCost(int i) {
        if (i <= 1)
            return 0;

        if (memo[i] != -1)
            return memo[i];

        int a = minCost(i - 2) + cost[i - 2];
        int b = minCost(i - 1) + cost[i - 1];
        memo[i] = Math.min(a, b);

        return memo[i];
    }
    */
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        int[] dp = new int[n + 1];

        for (int i = 2; i <= n; i++) {
            int a = dp[i - 2] + cost[i - 2];
            int b = dp[i - 1] + cost[i - 1];

            dp[i] = Math.min(a, b);
        }

        return dp[n];
    }
}
