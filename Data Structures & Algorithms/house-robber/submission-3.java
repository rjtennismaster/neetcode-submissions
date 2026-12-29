class Solution {
    int[] memo;
    int[] nums;

    /*
    public int rob(int[] nums) {
        int n = nums.length;
        memo = new int[n];
        Arrays.fill(memo, -1);
        this.nums = nums;

        return robFrom(n - 1);
    }

    private int robFrom(int i) {
        if (i < 0)
            return 0;

        if (memo[i] != -1)
            return memo[i];

        int take = nums[i] + robFrom(i - 2);
        int skip = robFrom(i - 1);

        memo[i] = Math.max(take, skip);

        return memo[i];
    }
    */

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1)
            return nums[0];

        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(dp[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int take = nums[i] + dp[i - 2];
            int skip = dp[i - 1];

            dp[i] = Math.max(take, skip);
        }

        return dp[n - 1];
    }
}
