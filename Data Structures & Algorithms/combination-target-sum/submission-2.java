class Solution {
    List<List<Integer>> res;
    List<Integer> path;

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        path = new ArrayList<>();

        Arrays.sort(nums);
        backtrack(nums, 0, target);

        return res;
    }

    private void backtrack(int[] nums, int start, int remaining) {
        if (remaining == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < nums.length; i++) {
            if (remaining - nums[i] >= 0) {
                path.add(nums[i]);
                backtrack(nums, i, remaining - nums[i]);
                path.removeLast();
            }
        }
    }
}
