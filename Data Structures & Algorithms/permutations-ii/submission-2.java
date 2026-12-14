class Solution {
    List<List<Integer>> res;
    List<Integer> path;
    boolean[] used;

    public List<List<Integer>> permuteUnique(int[] nums) {
        res = new ArrayList<>();
        path = new ArrayList<>();
        used = new boolean[nums.length];

        Arrays.sort(nums);

        backtrack(nums);
        return res;    
    }

    private void backtrack(int[] nums) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (used[i])
                continue;
            
            if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1])
                continue;
            
            used[i] = true;
            path.add(nums[i]);

            backtrack(nums);

            path.removeLast();
            used[i] = false;
        }
    }
}