class Solution {
    /*
    int[] memo;
    public int tribonacci(int n) {
        memo = new int[n + 1];
        return trib(n);
    }

    private int trib(int i) {
        if (i == 0)
            return 0;

        if (i <= 2)
            return 1;

        if (memo[i] != 0)
            return memo[i];

        memo[i] = trib(i - 3) + trib(i - 2) + trib(i - 1);

        return memo[i];
    */
    public int tribonacci(int n) {
        if (n == 0)
            return 0;

        if (n <= 2)
            return 1;

        int[] dp = new int[n + 1];

        dp[1] = 1;
        dp[2] = 1;

        for (int i = 3; i <= n; i++) dp[i] = dp[i - 3] + dp[i - 2] + dp[i - 1];

        return dp[n];
    }
}