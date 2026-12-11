class Solution {
    public int subsetXORSum(int[] nums) {
        return dfs(nums, 0, 0);
    }

    private int dfs(int[] nums, int i, int xor) {
        if (i == nums.length) {
            return xor;
        }

        int skip = dfs(nums, i + 1, xor);
        int take = dfs(nums, i + 1, xor ^ nums[i]);

        return take + skip;
    }
}