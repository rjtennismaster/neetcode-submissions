class Solution {
    /*
    int[] memo;
    public int climbStairs(int n) {
        memo = new int[n + 1];
        return climb(n);
    }

    private int climb(int i) {
        if (i <= 2)
            return i;

        if (memo[i] != 0)
            return memo[i];

        memo[i] = climb(i - 2) + climb(i - 1);
        return memo[i];
    }
    */
    public int climbStairs(int n) {
        if (n <= 2)
            return n;
            
        int[] dp = new int[n + 1];

        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) dp[i] = dp[i - 2] + dp[i - 1];

        return dp[n];
    }
}
