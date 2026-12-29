class Solution {
    int[] memo;
    int[] nums;
    public int rob(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        memo = new int[n];
        Arrays.fill(memo, -1);
        return robFrom(n - 1);
    }
    
    private int robFrom(int i) {
        if (i < 0)
            return 0;
        
        if (memo[i] != -1)
            return memo[i];
        
        int take = robFrom(i - 2) + nums[i];
        int skip = robFrom(i - 1);
        
        memo[i] = Math.max(take, skip);
        
        return memo[i];
    }
}
