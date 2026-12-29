class Solution {
    /*
    int[] memo;
    int start;
    int[] nums;

    public int rob(int[] nums) {
        this.nums = nums;
        int n = nums.length;

        if (n == 1)
            return nums[0];

        int noFirst = solve(1, n - 1);
        int noLast = solve(0, n - 2);

        return Math.max(noFirst, noLast);
    }

    private int solve(int start, int end) {
        this.start = start;
        memo = new int[nums.length];
        Arrays.fill(memo, -1);

        return robFrom(end);
    }

    private int robFrom(int i) {
        if (i < start)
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

        int[] noFirst = Arrays.copyOfRange(nums, 1, n);
        int[] noLast = Arrays.copyOfRange(nums, 0, n - 1);

        return Math.max(robLine(noFirst), robLine(noLast));
    }

    private int robLine(int[] nums) {
        int n = nums.length;

        if (n == 1)
            return nums[0];

        int[] dp = new int[n];

        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);

        for (int i = 2; i < n; i++) {
            int skip = dp[i - 1];
            int take = nums[i] + dp[i - 2];

            dp[i] = Math.max(skip, take);
        }

        return dp[n - 1];
    }
}
