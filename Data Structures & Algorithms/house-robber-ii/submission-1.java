class Solution {
    int[] memo;
    int start;
    int[] nums;

    public int rob(int[] nums) {
        this.nums = nums;
        int n = nums.length;

        if (n == 1)
            return nums[0];

        int skipFirst = solve(1, n - 1);
        int skipLast = solve(0, n - 2);

        return Math.max(skipFirst, skipLast);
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
}
