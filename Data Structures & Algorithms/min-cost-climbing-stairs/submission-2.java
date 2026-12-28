class Solution {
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
