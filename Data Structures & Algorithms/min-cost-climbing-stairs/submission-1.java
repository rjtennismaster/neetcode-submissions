class Solution {
    int[] memo;
    int[] cost;
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        memo = new int[n + 1];
        Arrays.fill(memo, -1);
        this.cost = cost;
        
        return minCost(n);
    }

    private int minCost(int i) {
        if (i <= 1)
            return 0;
        
        if (memo[i] != -1)
            return memo[i];
        
        int a = minCost(i - 1) + cost[i - 1];
        int b = minCost(i - 2) + cost[i - 2];
        
        memo[i] = Math.min(a, b);
        return memo[i];
    }
}
