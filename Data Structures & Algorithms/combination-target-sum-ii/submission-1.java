class Solution {
    List<List<Integer>> res;
    List<Integer> path;

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        res = new ArrayList<>();
        path = new ArrayList<>();

        Arrays.sort(candidates);
        backtrack(candidates, 0, target);
        return res;
    }

    private void backtrack(int[] candidates, int start, int remaining) {
        if (remaining == 0) {
            res.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            // dupes
            if (i > start && candidates[i] == candidates[i - 1])
                continue;

            // too bing
            if (candidates[i] > remaining)
                break;

            path.add(candidates[i]);
            backtrack(candidates, i + 1, remaining - candidates[i]);
            path.removeLast();
        }
    }
}
