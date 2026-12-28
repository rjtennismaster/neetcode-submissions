class Solution {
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
        
        memo[i] = trib(i - 1) + trib(i - 2) + trib(i - 3);
        return memo[i];
    }
}